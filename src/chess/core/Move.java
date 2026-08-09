package chess.core;

import chess.pieces.Piece;

public class Move {
    private Colors colorPlayerMove;
    private Position positionFromPlayerMove;
    private Position positionToPlayerMove;
    private Piece capturedPiece;

    // constructor cu 4 parametrii pentru a accesa toate elementele private necesare
    // pentru implementarea regulilor de mutare
    public Move(Colors colorPlayerMove, Position positionFromPlayerMove, Position positionToPlayerMove, Piece capturedPiece) {
        this.colorPlayerMove = colorPlayerMove;
        this.positionFromPlayerMove = positionFromPlayerMove;
        this.positionToPlayerMove = positionToPlayerMove;
        this.capturedPiece = capturedPiece;
    }

    // getter si setter pentru a afla culoarea jucatorului care a facut mutarea
    public Colors getColorPlayerMove() {
        return colorPlayerMove;
    }
    public void setColorPlayerMove(Colors colorPlayerMove) {
        this.colorPlayerMove = colorPlayerMove;
    }

    // getter si setter pentru a accesa si modifica pozitia de la care a plecat piesa
    public Position getPositionFromPlayerMove() {
        return positionFromPlayerMove;
    }
    public void setPositionFromPlayerMove(Position positionFromPlayerMove) {
        this.positionFromPlayerMove = positionFromPlayerMove;
    }

    // getter si setter pentru a accesa si modifica pozitia la care a ajuns piesa
    public Position getPositionToPlayerMove() {
        return positionToPlayerMove;
    }
    public void setPositionToPlayerMove(Position positionToPlayerMove) {
        this.positionToPlayerMove = positionToPlayerMove;
    }

    // getter si setter pentru a accesa si modifica piesa capturata
    // poate returna null daca nu s-a capturat nimic
    public Piece getCapturedPiece() {
        return capturedPiece;
    }
    public void setCapturedPiece(Piece capturedPiece) {
        this.capturedPiece = capturedPiece;
    }
}
