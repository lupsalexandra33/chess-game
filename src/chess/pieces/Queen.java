package chess.pieces;

import chess.core.Colors;
import chess.core.Position;
import chess.strategies.QueenMoveStrategy;

public class Queen extends Piece {
    public char type() {
        return 'Q';
    }
    public Queen(Colors color, Position position) {
        super(color, position);
        this.setMoveStrategy(new QueenMoveStrategy());
    }
}
