package chess.strategies;

import chess.core.Board;
import chess.core.Colors;
import chess.core.Position;
import chess.pieces.Pawn;
import chess.pieces.Piece;

import java.util.ArrayList;
import java.util.List;

public class BlackPawnMoveStrategy implements MoveStrategy {
    @Override
    public List<Position> getPossibleMoves(Board board, Position currentPosition) {
        List<Position> pawnPositions = new ArrayList<>();

        // avem pion negru, forwardDirection = -1
        // stanga-sus
        Position captureLeft = currentPosition.getPositionAtCoordinates(-1, -1);
        if (captureLeft != null) {
            Piece pieceToCapture = board.getPieceAt(captureLeft);
            if (pieceToCapture != null && pieceToCapture.getColor() != Colors.BLACK) {
                pawnPositions.add(captureLeft);
            }
        }

        // dreapta-sus
        Position captureRight = currentPosition.getPositionAtCoordinates(1, -1);
        if (captureRight != null) {
            Piece pieceToCapture = board.getPieceAt(captureRight);
            if (pieceToCapture != null && pieceToCapture.getColor() != Colors.BLACK) {
                pawnPositions.add(captureRight);
            }
        }

        Position oneStepForward = currentPosition.getPositionAtCoordinates(0, -1);
        if (oneStepForward != null) {
            Piece possiblePiece = board.getPieceAt(oneStepForward);
            // mutarea cu un pas este posibila doar daca patratul este liber
            if (possiblePiece == null) {
                pawnPositions.add(oneStepForward);
                // verificare pt 2 pasi
                if (Pawn.isFirstMove(currentPosition, Colors.BLACK)) {
                    Position twoStepsForward = currentPosition.getPositionAtCoordinates(0, -2);
                    // verificam in ce stadiu se afla patratul 2
                    if (twoStepsForward != null) {
                        Piece possiblePiece2 = board.getPieceAt(twoStepsForward);
                        if(possiblePiece2 == null) {
                            pawnPositions.add(twoStepsForward);
                        }
                    }
                }
            }
        }
        return pawnPositions;
    }
}
