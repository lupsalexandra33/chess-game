package chess.pieces;

import chess.core.Colors;
import chess.core.Position;
import chess.strategies.KnightMoveStrategy;

public class Knight extends Piece {
    public char type() {
        return 'N';
    }
    public Knight(Colors color, Position position) {
        super(color, position);
        this.setMoveStrategy(new KnightMoveStrategy());
    }
}
