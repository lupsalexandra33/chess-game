package chess.pieces;

import chess.core.Colors;
import chess.core.Position;
import chess.strategies.RookMoveStrategy;

public class Rook extends Piece {
    public char type() {
        return 'R';
    }
    public Rook(Colors color, Position position) {
        super(color, position);
        this.setMoveStrategy(new RookMoveStrategy());
    }
}
