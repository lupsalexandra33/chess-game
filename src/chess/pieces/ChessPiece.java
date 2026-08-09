package chess.pieces;

import chess.core.Board;
import chess.core.Position;

import java.util.*;
public interface ChessPiece {
    List<Position> getPossibleMoves(Board board);
    boolean checkForCheck(Board board, Position kingPosition);
    char type();
}
