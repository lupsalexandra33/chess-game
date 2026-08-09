package chess.strategies;

import chess.core.GameResult;
import chess.pieces.Piece;

public class CalculateChessScore implements ScoreStrategy {
    @Override
    public int getScoreAtCapture(Piece pieceType) {
        if(pieceType.type() == 'Q') {
            return 90;
        } else if(pieceType.type() == 'R') {
            return 50;
        } else if(pieceType.type() == 'N' || pieceType.type() == 'B') {
            return 30;
        } else if(pieceType.type() == 'P') {
            return 10;
        }
        return 0;
    }

    @Override
    public int getFinishedGameScore(GameResult result) {
        if(result == GameResult.WIN) {
            return 300;
        } else if(result == GameResult.LOSS) {
            return -300;
        } else if(result == GameResult.PLAYER1_RESIGN) {
            return -150;
        } else if(result == GameResult.PLAYER2_RESIGN) {
            return 150;
        }
        return 0;
    }
}
