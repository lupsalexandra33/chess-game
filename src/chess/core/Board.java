package chess.core;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

import chess.pieces.Piece;
import chess.data.PieceFactory;
import chess.core.exceptions.InvalidMoveException;

public class Board {
	private TreeSet<ChessPair<Position, Piece>> packagePieces;
	public Board(List<ChessPair<Position, Piece>> boardScheme) {
		this.packagePieces = new TreeSet<>(boardScheme);
	}
	public Board() {
		this.packagePieces = new TreeSet<ChessPair<Position, Piece>>();
        this.initialize();
	}

	public TreeSet<ChessPair<Position, Piece>> getChessPieces() {
		return this.packagePieces;
	}

	public void initialize() {
		packagePieces.clear();

        // initializam piesele albe pe tabla
        for(int j = 1; j <= 2; j++) {
            for (char i = 'A'; i <= 'H'; i++) {
                Piece piesaTabla = PieceFactory.factoryInitialize(Colors.WHITE, i, j);
                packagePieces.add(new ChessPair<>(new Position(i,j), piesaTabla));
            }
        }

        // initializam piesele negre pe tabla
        for(int j = 7; j <= 8; j++) {
            for (char i = 'A'; i <= 'H'; i++) {
                Piece piesaTabla = PieceFactory.factoryInitialize(Colors.BLACK, i, j);
                packagePieces.add(new ChessPair<>(new Position(i,j), piesaTabla));
            }
        }
    }

	// am creat functia applyMove intrucat ne ajuta atat in movePiece, cat si in isValidMove
	public void applyMove(Position from, Position to) {
		Piece fromPiece = this.getPieceAt(from);
		Piece capturedPiece = this.getPieceAt(to);

		if (fromPiece == null) {
			return;
		}

		// eliminam piesa FROM din tabla
		packagePieces.remove(new ChessPair<>(from, fromPiece));

		// eliminam piesa TO din tabla (daca se afla piesa la pozitia respectiva)
		if (capturedPiece != null) {
			packagePieces.remove(new ChessPair<>(to, capturedPiece));
		}

		fromPiece.setPosition(to);
		ChessPair<Position, Piece> newPair = new ChessPair<>(to, fromPiece);
		packagePieces.add(newPair);
	}

	public void movePiece(Position from, Position to) throws InvalidMoveException {
		if (!isValidMove(from, to)) {
			throw new InvalidMoveException();
		}

		Piece fromPiece = getPieceAt(from);

		this.applyMove(from, to);

		if (fromPiece.type() == 'P') {
			if(to.getY() == 1 || to.getY() == 8) {
				// inseamna ca pionul a ajuns la culoarea opusa => transformam in REGINA || TURA || NEBUN || CAL
                char promotionType = 'Q'; // Default este Regina

                // deschidem fereastra de selectie pentru utilizator
                String[] options = {"Queen", "Rook", "Bishop", "Knight"};
                int response = javax.swing.JOptionPane.showOptionDialog(null,
                        "Pawn reached the end! Choose promotion:",
                        "Promotion",
                        javax.swing.JOptionPane.DEFAULT_OPTION,
                        javax.swing.JOptionPane.PLAIN_MESSAGE,
                        null, options, options[0]);
                if (response == 1) {
                    promotionType = 'R';
                } else if (response == 2) {
                    promotionType = 'B';
                } else if (response == 3) {
                    promotionType = 'N';
                } else {
                    promotionType = 'Q';
                }

                Piece newPiece = PieceFactory.factoryPawn(promotionType, fromPiece.getColor(), to);

				// eliminam pionul adaugat de applyMove pe tabla, apoi il inlocuim cu noua regina
				packagePieces.remove(new ChessPair<>(to, fromPiece));
				packagePieces.add(new ChessPair<>(to, newPiece));
			}
		}
	}

	public Piece getPieceAt(Position position) {
		for(ChessPair<Position, Piece> piesa : packagePieces) {
			if(piesa.getKey().equals(position)) {
				return piesa.getValue();
			}
		}
		return null;
	}

	public Position findKingPosition(Colors color) {
		for (ChessPair<Position, Piece> pair : packagePieces) {
			Piece piece = pair.getValue();
			if (piece.type() == 'K' && piece.getColor() == color) {
				return piece.getPosition();
			}
		}
		return null;
	}

	public boolean isPositionAttacked(Position position, Colors attackingColor) {
		if (position == null) return false;

		List<Piece> attackingPieces = new ArrayList<>();
		for(ChessPair<Position, Piece> pair : packagePieces) {
			if(pair.getValue().getColor() == attackingColor) {
				attackingPieces.add(pair.getValue());
			}
		}

		for (Piece attacker : attackingPieces) {
			if (attacker.checkForCheck(this, position)) {
				return true;
			}
		}
		return false;
	}

	public boolean isValidMove(Position from, Position to) {
		if(from == null) {
			return false; // nu exista mutarea de la care plecam
		}

		if(from.equals(to)) {
			return false; // nu avem ce mutare sa facem
		}

		Piece fromPiece = getPieceAt(from);
		List<Position> possibleMoves;
		// acum cautam mutarile valide pe care le putem realiza din pozitia from
		if(fromPiece != null) {
			possibleMoves = fromPiece.getPossibleMoves(this);
		}
		else {
			return false;
		}

		if (!possibleMoves.contains(to)) {
			return false; // mutarea nu este valida din punct de vedere mecanic
		}

		// acum ramane de verificat validitatea pozitiei in raport cu regele
		Piece capturedPiece = getPieceAt(to);
		ChessPair<Position, Piece> capturedPair = null;
		Position originalPosition = fromPiece.getPosition();
		Colors playerColor = fromPiece.getColor();
		Colors opponentColor;

		if(playerColor == Colors.WHITE) {
			opponentColor = Colors.BLACK;
		}
		else opponentColor = Colors.WHITE;

		ChessPair<Position, Piece> originalPair = new ChessPair<>(from, fromPiece);
		if(capturedPiece != null) {
			capturedPair = new ChessPair<>(to, capturedPiece);
		}

		this.applyMove(from, to);

		Position kingPosition = findKingPosition(playerColor);
		boolean kingStatus = true;
		if(isPositionAttacked(kingPosition, opponentColor)) {
			kingStatus = false;
		}

		// anularea mutarii
		packagePieces.remove(new ChessPair<>(to, fromPiece));
		fromPiece.setPosition(originalPosition);
		packagePieces.add(originalPair);
		if (capturedPair != null) {
			packagePieces.add(capturedPair);
		}
		return kingStatus;
	}
}
