package chess.core;

import chess.core.exceptions.InvalidMoveException;
import chess.pieces.Piece;

import java.util.*;

public class Player {
    private String playerName;
    private Colors color;
    private List<Piece> pieces;
    private TreeSet<ChessPair<Position, Piece>> sortedPieces;
    private int points;

    public String getPlayerName() {
        return playerName;
    }

    public Colors getPlayerColor() {
        return color;
    }

    public int getPoints() {
        return points;
    }

    public List<Piece> getCapturedPieces() {
        return pieces;
    }

    public Player(String playerName, Colors color) {
        this.playerName = playerName;
        this.color = color;
        this.pieces = new ArrayList<>();
        this.sortedPieces = new TreeSet<>();
        this.points = 0;
    }

    public void makeMove(Position from, Position to, Board board) throws InvalidMoveException {
        Piece pieceToMove = board.getPieceAt(from);
        if (pieceToMove == null || pieceToMove.getColor() != this.color) {
            throw new InvalidMoveException();
        }
        Piece capturedPiece = board.getPieceAt(to);
        board.movePiece(from, to);

        if (capturedPiece != null) {
            this.pieces.add(capturedPiece);
        }
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public List<ChessPair<Position, Piece>> getOwnedPieces() {
        return new ArrayList<>(sortedPieces);
    }

    public void updatedPieces(Board board) {
        sortedPieces.clear();
        for (ChessPair<Position, Piece> pair : board.getChessPieces()) {
            if (pair.getValue().getColor() == this.color) {
                sortedPieces.add(pair);
            }
        }
    }
}
