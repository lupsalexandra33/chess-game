package chess.observers;

import chess.Main;
import chess.core.Game;
import chess.core.GameResult;
import chess.core.Move;
import chess.core.Player;
import chess.pieces.Piece;
import chess.strategies.ScoreStrategy;

public class ScoreManager implements GameObserver {
    // creem un camp pentru strategie
    private ScoreStrategy scoreStrategy;

    // variabila in cadrul careia vom calcula scorul
    private int score = 0;

    // implementam getter si setter pentru a calcula scorul
    public ScoreStrategy getScoreStrategy() {
        return scoreStrategy;
    }

    public void setScoreStrategy(ScoreStrategy strategy) {
        this.scoreStrategy = strategy;
    }

    @Override
    public void onMoveMade(Move move) {
        // luam jocul curent din Main
        Game currentGame = Main.getInstance().getCurrentGame();
        if (currentGame.checkForCheckMate() || currentGame.checkForDrawByRepetition()) {
            GameResult result = currentGame.getGameResult();
            score = score + scoreStrategy.getFinishedGameScore(result);

            Main.getInstance().getCurrentUser().applyFinalScore(this.score);
        }
    }

    @Override
    public void onPieceCaptured(Piece piece) {
        score = score + scoreStrategy.getScoreAtCapture(piece);
    }

    @Override
    public void onPlayerSwitch(Player currentPlayer) {
        // nu avem nevoie de aceasta metoda pentru calculul scorului
        // e necesara in Interface
    }
}
