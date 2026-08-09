package chess.ui;

import chess.core.Game;
import chess.core.Move;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class DisplayGameInformation extends JDialog {

    public DisplayGameInformation(JFrame parent, Game game) {
        super(parent, "Game Info", true);
        setSize(400, 500);
        setLocationRelativeTo(parent);

        setLayout(new BorderLayout());

        JLabel titlu = new JLabel("Information for Game no. " + game.getId(), SwingConstants.CENTER);
        titlu.setFont(new Font("Arial", Font.BOLD, 16));
        add(titlu, BorderLayout.NORTH);

        JTextArea historyArea = new JTextArea();
        historyArea.setEditable(false);

        StringBuilder sb = new StringBuilder();
        List<Move> history = game.getMoveHistory();

        for (int i = 0; i < history.size(); i++) {
            Move m = history.get(i);
            String log = m.getPositionFromPlayerMove() + " -> " + m.getPositionToPlayerMove();

            if (m.getCapturedPiece() != null) {
                log = log + " (captured " + m.getCapturedPiece().type() + ")";
            }
            sb.append((i + 1) + ". " + log + "\n");
        }

        historyArea.setText(sb.toString());

        add(new JScrollPane(historyArea), BorderLayout.CENTER);

        JButton btnClose = new JButton("Close");
        btnClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        add(btnClose, BorderLayout.SOUTH);

        setVisible(true);
    }
}
