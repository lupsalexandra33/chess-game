package chess.core;

import chess.observers.GameObserver;
import chess.observers.GameSubject;
import chess.pieces.Piece;

import java.util.ArrayList;
import java.util.List;

public class Game implements GameSubject {
	private int gameId;
	private Board chessBoard;
	private List<Player> players;
	private List<Move> moveHistory;
	private int indexPlayer;
    private int matchScore = 0;

    public void addMatchPoints(int points) {
        this.matchScore += points;
    }

    public int getMatchScore() {
        return this.matchScore;
    }
    // creem un atribut privat si pentru lista de tip GameObserver
    private List<GameObserver> observers = new ArrayList<>();

    // creem un atribut care sa ne seteze starea jocului la final
    private GameResult gameResult;

    public GameResult getGameResult() {
        return gameResult;
    }

	public int getId() {
		return gameId;
	}

	public Board getChessBoard() {
		return chessBoard;
	}

	public List<Player> getPlayers() {
		return players;
	}

	public List<Move> getMoveHistory() {
		return moveHistory;
	}

	public int getIndexPlayer() {
		return indexPlayer;
	}

    public Game(int gameId, Player player1, Player player2) {
		this.gameId = gameId;
		this.chessBoard = new Board();
		this.players = new ArrayList<>();
		this.players.add(player1);
		this.players.add(player2);
		this.moveHistory = new ArrayList<>();
		this.indexPlayer = 0;
	}

	public Game(int gameId, Board chessBoard, List<Player> players, List<Move> moveHistory, int indexPlayer) {
		this.gameId = gameId;
		this.chessBoard = chessBoard;
		this.players = players;
		this.moveHistory = moveHistory;
		this.indexPlayer = indexPlayer;
	}

	public Player getCurrentPlayer() {
		if (players.size() < 2 || indexPlayer < 0 || indexPlayer >= players.size()) return null;
		return players.get(indexPlayer);
	}

	public void switchPlayer() {
        this.indexPlayer = 1 - this.indexPlayer;
        if (checkForCheckMate()) {
            Move lastMove = null;
            if (!moveHistory.isEmpty()) {
                lastMove = moveHistory.get(moveHistory.size() - 1);
            }
            notifyObserversonMoveMade(lastMove);
        }
        notifyObserversonPlayerSwitch(getCurrentPlayer());
	}

	public void addMove(Player p, Position from, Position to, Piece captured) {
        if (captured != null && captured.getColor() != p.getPlayerColor()) {
            this.notifyObserversonPieceCaptured(captured);
        }

        Move move = new Move(p.getPlayerColor(), from, to, captured);
        this.moveHistory.add(move);
        this.notifyObserversonMoveMade(move);
	}

	public boolean isCurrentPlayerInCheck() {
		Player currentPlayer = getCurrentPlayer();
		Colors currentColor = currentPlayer.getPlayerColor();
		Position kingPosition = chessBoard.findKingPosition(currentColor);
		Colors opponentColor;
		if (currentColor == Colors.WHITE) {
			opponentColor = Colors.BLACK;
		} else {
			opponentColor = Colors.WHITE;
		}
		return chessBoard.isPositionAttacked(kingPosition, opponentColor);
	}

	public boolean checkForDrawByRepetition() {
		if (moveHistory.size() < 6) {
			return false;
		}
		int size = moveHistory.size();
		Move m1 = moveHistory.get(size - 1);
		Move m2 = moveHistory.get(size - 2);
		Move m3 = moveHistory.get(size - 3);
		Move m4 = moveHistory.get(size - 4);
		Move m5 = moveHistory.get(size - 5);
		Move m6 = moveHistory.get(size - 6);

		boolean repetition = theMoveIsEqualWith(m1, m3) && theMoveIsEqualWith(m3, m5) && theMoveIsEqualWith(m2, m4) && theMoveIsEqualWith(m4, m6);
		if (repetition == true) {
            this.gameResult = GameResult.DRAW;
			return true;
		}
		return false;
	}

	private boolean theMoveIsEqualWith(Move a, Move b) {
		if (a.getColorPlayerMove() != b.getColorPlayerMove()) {
			return false;
		}
		return a.getPositionFromPlayerMove().equals(b.getPositionToPlayerMove()) && a.getPositionToPlayerMove().equals(b.getPositionFromPlayerMove());
	}

	public boolean checkForCheckMate() {
		Player currentPlayer = getCurrentPlayer();
		if (currentPlayer == null) return false;
		Colors currentColor = currentPlayer.getPlayerColor();
		if (checkForDrawByRepetition()) {
			return true;
		}

		boolean hasLegalMove = false;
		List<Piece> ownedPieces = new ArrayList<>();
		for (ChessPair<Position, Piece> pair : chessBoard.getChessPieces()) {
			if (pair.getValue().getColor() == currentColor) {
				ownedPieces.add(pair.getValue());
			}
		}

		for (Piece piece : ownedPieces) {
			Position from = piece.getPosition();
			List<Position> possibleDestinations = piece.getPossibleMoves(chessBoard);

			for (Position to : possibleDestinations) {
				try {
					if (chessBoard.isValidMove(from, to)) {
						hasLegalMove = true;
						break;
					}
				} catch (Exception e) {}
			}
			if (hasLegalMove) {
				break;
			}
		}
		boolean inCheck = isCurrentPlayerInCheck();
		if (inCheck && !hasLegalMove) {
			if (currentColor == Colors.WHITE) {
                this.gameResult = GameResult.LOSS;
			} else {
                this.gameResult = GameResult.WIN;
			}
			return true;
		} else if (!inCheck && !hasLegalMove) {
            this.gameResult = GameResult.DRAW;
			return true;
		}
		return false;
	}

    // implementam mai jos metodele pentru subiect
    @Override
    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(GameObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObserversonPieceCaptured(Piece capturedPiece) {
        for (GameObserver observer : observers) {
            observer.onPieceCaptured(capturedPiece);
        }
    }

    @Override
    public void notifyObserversonPlayerSwitch(Player player) {
        for (GameObserver observer : observers) {
            observer.onPlayerSwitch(player);
        }
    }

    @Override
    public void notifyObserversonMoveMade(Move newMove) {
        for (GameObserver observer : observers) {
            observer.onMoveMade(newMove);
        }
    }

    public void clearObservers() {
        this.observers.clear();
    }
}