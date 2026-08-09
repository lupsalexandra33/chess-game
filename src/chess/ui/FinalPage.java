package chess.ui;

import chess.core.GameResult;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FinalPage extends JPanel {
    private MainFrame parent;

    public FinalPage(MainFrame parent, GameResult result, int matchScore, int totalScore) {
        this.parent = parent;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setOpaque(false);

        JLabel titlu = new JLabel("Chess Master");
        titlu.setForeground(Color.LIGHT_GRAY);
        titlu.setFont(new Font("Georgia", Font.BOLD, 50));
        titlu.setAlignmentX(Component.CENTER_ALIGNMENT);

        String message = "";
        if (result == GameResult.WIN) {
            message = "VICTORY! Congratulations, you won!";
        } else if (result == GameResult.LOSS) {
            message = "DEFEAT! Better luck next time.";
        } else if (result == GameResult.DRAW) {
            message = "STALEMATE! The game ended in a draw.";
        } else if (result == GameResult.PLAYER1_RESIGN) {
            message = "GAME OVER! You have resigned.";
        } else if (result == GameResult.PLAYER2_RESIGN) {
            message = "GAME OVER! Computer resigned.";
        }

        JLabel mesajStatus = new JLabel(message);
        mesajStatus.setFont(new Font("Georgia", Font.BOLD, 28));
        mesajStatus.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Mesaj pentru punctele câștigate în acest meci
        JLabel mesajMeci = new JLabel("Match Points: " + matchScore);
        mesajMeci.setForeground(Color.WHITE);
        mesajMeci.setFont(new Font("Georgia", Font.PLAIN, 20));
        mesajMeci.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel mesajTotal = new JLabel("Total Account Balance: " + totalScore + " points");
        mesajTotal.setForeground(Color.CYAN);
        mesajTotal.setFont(new Font("Georgia", Font.ITALIC, 22));
        mesajTotal.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Buton pentru revenire la meniu
        JButton btnBack = new JButton("Back to Main Menu");
        btnBack.setBackground(Color.GREEN);
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnBack.setPreferredSize(new Dimension(300, 50));
        btnBack.setMaximumSize(new Dimension(300, 50));
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnBack.setFocusPainted(false);

        this.add(Box.createVerticalStrut(120));
        this.add(titlu);
        this.add(Box.createVerticalStrut(40));
        this.add(mesajStatus);
        this.add(Box.createVerticalStrut(10));
        this.add(mesajMeci);
        this.add(Box.createVerticalStrut(15));
        this.add(mesajTotal);
        this.add(Box.createVerticalStrut(60));
        this.add(btnBack);

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                parent.showMainMenu();
            }
        });
    }
}