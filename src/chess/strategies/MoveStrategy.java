package chess.strategies;

import chess.core.Board;
import chess.core.Position;

import java.util.List;

public interface MoveStrategy {
    List<Position> getPossibleMoves(Board board, Position from);
}

