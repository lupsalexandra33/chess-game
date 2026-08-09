package chess.strategies;

import chess.core.Board;
import chess.core.Position;
import chess.pieces.Piece;

import java.util.ArrayList;
import java.util.List;

public class KnightMoveStrategy implements MoveStrategy {
    @Override
    public List<Position> getPossibleMoves(Board board, Position currentPosition) {
        List<Position> knightPositions = new ArrayList<>();

        for (int x = -2; x <= 2; x++) {
            for (int y = -2; y <= 2; y++) {
                if (x == 0 && y == 0) continue;
                if ((x * x + y * y) == 5) {
                    Position nextPossiblePosition = currentPosition.getPositionAtCoordinates(x, y);
                    if(nextPossiblePosition != null) {
                        Piece possiblePiece = board.getPieceAt(nextPossiblePosition);
                        if(possiblePiece == null) {
                            // inseamna ca nu avem nicio piesa la pozitia respectiva, drept urmare putem adauga
                            // in lista pozitia
                            knightPositions.add(nextPossiblePosition);
                        } else {
                            if(possiblePiece.getColor() != board.getPieceAt(currentPosition).getColor()) {
                                // daca avem in fata o piesa de culoare opusa, o putem captura
                                knightPositions.add(nextPossiblePosition);
                            }
                        }
                    }
                }
            }
        }
        return knightPositions;
    }
}
