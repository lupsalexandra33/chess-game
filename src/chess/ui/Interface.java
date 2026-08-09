package chess.ui;

import chess.Main;
import chess.data.User;
import chess.core.*;
import chess.observers.GameObserver;
import chess.pieces.Piece;
import chess.strategies.CalculateChessScore;
import chess.strategies.ScoreStrategy;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Interface implements GameObserver {
    private MainFrame frame;

    public Interface(MainFrame frame) {
        this.frame = frame;
    }

    @Override
    public void onMoveMade(Move move) {
        Game currentGame = Main.getInstance().getCurrentGame();
        User currentUser = Main.getInstance().getCurrentUser();

        if (currentGame.checkForCheckMate() || currentGame.checkForDrawByRepetition()) {
            GameResult result = currentGame.getGameResult();
            ScoreStrategy scorer = new CalculateChessScore();

            int bonusFinal = scorer.getFinishedGameScore(result);
            int puncteMeciCurent = currentGame.getMatchScore() + bonusFinal;

            currentUser.applyFinalScore(puncteMeciCurent);

            String message = "";
            if (result == GameResult.WIN) {
                message = "VICTORY! Congratulations, you won!";
            } else if (result == GameResult.LOSS) {
                message = "DEFEAT! Better luck next time.";
            } else if (result == GameResult.DRAW) {
                message = "STALEMATE! The game ended in a draw.";
            } else if (result == GameResult.PLAYER1_RESIGN) {
                message = "GAME OVER! You have resigned.";
            } else if (result == GameResult.PLAYER2_RESIGN) {
                message = "GAME OVER! Computer resigned.";
            }
            JOptionPane.showMessageDialog(null, message, "Game Finished", JOptionPane.INFORMATION_MESSAGE);
            currentUser.removeGame(currentGame);
            Main.getInstance().getExistentGames().remove(currentGame.getId());

            new chess.data.ParsedData().write();

            frame.showFinalPage(result, puncteMeciCurent, currentUser.getPoints());
        }
    }

    @Override
    public void onPieceCaptured(Piece piece) {

    }

    @Override
    public void onPlayerSwitch(Player currentPlayer) {
        if (currentPlayer.getPlayerName().equals("computer")) {
            Game game = Main.getInstance().getCurrentGame();
            Board board = Main.getInstance().getCurrentGame().getChessBoard();
            ScoreStrategy scorer = new CalculateChessScore();

            currentPlayer.updatedPieces(board);
            List<Move> listingMoves = new ArrayList<>();

            for(ChessPair<Position, Piece> cp : currentPlayer.getOwnedPieces()) {
                Position from = cp.getKey();
                Piece piesa = cp.getValue();

                // accesam piesele pe care le putem accesa
                List<Position> possibleMoves = piesa.getPossibleMoves(board);

                for(Position to : possibleMoves) {
                    // verificam daca exista o piesa la destinatie
                    if (board.isValidMove(from, to)) {
                        Piece potentialCapture = board.getPieceAt(to);
                        if (potentialCapture != null && potentialCapture.getColor() == currentPlayer.getPlayerColor()) {
                            continue;
                        }
                        listingMoves.add(new Move(currentPlayer.getPlayerColor(), from, to, potentialCapture));
                    }
                }
            }
            if (!listingMoves.isEmpty()) {
                Move bestMove = listingMoves.get(0);
                int maxScore = -1;
                for (Move m : listingMoves) {
                    int currentMoveScore = 0;
                    if (m.getCapturedPiece() != null) {
                        currentMoveScore = scorer.getScoreAtCapture(m.getCapturedPiece());
                    }
                    if (currentMoveScore > maxScore) {
                        maxScore = currentMoveScore;
                        bestMove = m;
                    }
                }
                try {
                    Piece piesaDeCapturat = board.getPieceAt(bestMove.getPositionToPlayerMove());
                    board.movePiece(bestMove.getPositionFromPlayerMove(), bestMove.getPositionToPlayerMove());
                    game.addMove(currentPlayer, bestMove.getPositionFromPlayerMove(), bestMove.getPositionToPlayerMove(), piesaDeCapturat);

                    frame.getChessTable().displayPieces();
                    game.switchPlayer();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
