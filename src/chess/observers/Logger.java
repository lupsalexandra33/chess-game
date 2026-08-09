package chess.observers;

import javax.swing.JTextArea;
import chess.core.Move;
import chess.core.Player;
import chess.pieces.Piece;
import chess.ui.ChessTable;

public class Logger implements GameObserver {
    private JTextArea display;
    private ChessTable table;

    public Logger(JTextArea display, ChessTable table) {
        this.display = display;
        this.table = table;
    }

    @Override
    public void onMoveMade(Move move) {
        String log = move.getPositionFromPlayerMove() + " -> " + move.getPositionToPlayerMove();
        if (move.getCapturedPiece() != null) {
            char pieceType = move.getCapturedPiece().type();
            log = log + "  (captured " + pieceType + ")";
        }
        display.append(log + "\n");
    }

    @Override
    public void onPieceCaptured(Piece piece) {
        this.table.updateCapturedIcons(piece);
    }

    @Override
    public void onPlayerSwitch(Player currentPlayer) {

    }
}