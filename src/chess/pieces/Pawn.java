package chess.pieces;

import chess.core.Colors;
import chess.core.Position;
import chess.strategies.BlackPawnMoveStrategy;
import chess.strategies.WhitePawnMoveStrategy;

public class Pawn extends Piece {
    public char type() {
        return 'P';
    }

    public Pawn(Colors color, Position position) {
        super(color, position);
        if(this.getColor() == Colors.WHITE) {
            this.setMoveStrategy(new WhitePawnMoveStrategy());
        } else if(this.getColor() == Colors.BLACK) {
            this.setMoveStrategy(new BlackPawnMoveStrategy());
        }
    }

    // daca e prima mutare a pionului, putem avansa chiar cu doua pozitii
    public static boolean isFirstMove(Position currentPosition, Colors color) {
        if((currentPosition.getY() == 2 && color == Colors.WHITE) || (currentPosition.getY() == 7 && color == Colors.BLACK)) {
            return true;
        }
        return false;
    }
}
