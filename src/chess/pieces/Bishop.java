package chess.pieces;

import chess.core.Colors;
import chess.core.Position;
import chess.strategies.BishopMoveStrategy;

public class Bishop extends Piece {
    public char type() {
        return 'B';
    }
    public Bishop(Colors color, Position position) {
        super(color, position);
        this.setMoveStrategy(new BishopMoveStrategy());
    }
}
