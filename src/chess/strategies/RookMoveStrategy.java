package chess.strategies;

import chess.core.Board;
import chess.core.Position;
import chess.pieces.Piece;

import java.util.ArrayList;
import java.util.List;

public class RookMoveStrategy implements MoveStrategy {
    @Override
    public List<Position> getPossibleMoves(Board board, Position currentPosition) {
        List<Position> rookPositions = new ArrayList<>();

        // implementam directiile: sus, jos, stanga, dreapta
        for(int x = -1; x <= 1; x++) {
            for(int y = -1; y <= 1; y++) {
                if ((x == 0 && y != 0) || (x != 0 && y == 0)) {
                    for(int i = 1; i <= 8; i++) {
                        Position nextPossiblePosition = currentPosition.getPositionAtCoordinates(x * i, y * i);
                        if(nextPossiblePosition == null) {
                            break;
                        } else {
                            Piece possiblePiece = board.getPieceAt(nextPossiblePosition);
                            if(possiblePiece == null) {
                                // inseamna ca nu avem nicio piesa la pozitia respectiva, drept urmare putem adauga
                                // in lista pozitia
                                rookPositions.add(nextPossiblePosition);
                            } else {
                                if(possiblePiece.getColor() != board.getPieceAt(currentPosition).getColor()) {
                                    // daca avem in fata o piesa de culoare opusa, o putem captura
                                    rookPositions.add(nextPossiblePosition);
                                }
                                break;
                            }
                        }
                    }
                }
            }
        }
        return rookPositions;
    }
}
