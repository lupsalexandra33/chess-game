package chess.observers;

import chess.core.Move;
import chess.core.Player;
import chess.pieces.Piece;

// creem o interfata pentru subiect
public interface GameSubject {
    void addObserver(GameObserver observer);
    void removeObserver(GameObserver observer);
    void notifyObserversonMoveMade(Move move);
    void notifyObserversonPieceCaptured(Piece piece);
    void notifyObserversonPlayerSwitch(Player player);
}
