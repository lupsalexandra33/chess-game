package chess.observers;

import chess.core.Move;
import chess.core.Player;
import chess.pieces.Piece;

// interfata de tip Observer a contractului
public interface GameObserver {
    void onMoveMade(Move move);
    void onPieceCaptured(Piece piece);
    void onPlayerSwitch(Player currentPlayer);
}
