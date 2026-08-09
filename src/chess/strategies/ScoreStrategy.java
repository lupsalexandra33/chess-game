package chess.strategies;

import chess.core.GameResult;
import chess.pieces.Piece;

public interface ScoreStrategy {
    int getScoreAtCapture(Piece pieceType);
    int getFinishedGameScore(GameResult result);
}
