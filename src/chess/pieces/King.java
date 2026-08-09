package chess.pieces;

import chess.core.Colors;
import chess.core.Position;
import chess.strategies.KingMoveStrategy;

public class King extends Piece {
    public char type() {
        return 'K';
    }
    public King(Colors color, Position position) {
        super(color, position);
        this.setMoveStrategy(new KingMoveStrategy());
    }
}
