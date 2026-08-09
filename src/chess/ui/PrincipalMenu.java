package chess.ui;

import chess.Main;
import chess.core.Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PrincipalMenu extends JPanel {
    private MainFrame parent;

    public PrincipalMenu(MainFrame parent) {
        this.parent = parent;

        // adaugam aceasta linie pentru a ni se asigura ca elementele vor veni unul dupa celalalt
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // cream titlul si ii adaugam detaliile necesare
        JLabel titlu = new JLabel("Chess Master");

        titlu.setForeground(Color.LIGHT_GRAY);
        titlu.setFont(new Font("Georgia", Font.BOLD, 45));
        titlu.setAlignmentX(Component.CENTER_ALIGNMENT);
        // dedesubt adaugam un mesaj de Welcome Back

        JLabel mesaj = new JLabel("Main Menu");
        mesaj.setForeground(Color.WHITE);
        mesaj.setFont(new Font("Georgia", Font.BOLD, 15));
        mesaj.setAlignmentX(Component.CENTER_ALIGNMENT);

        // cream butonul de start game
        JButton btnStart = new JButton("Start New Game");
        btnStart.setBackground(Color.GREEN);
        btnStart.setForeground(Color.WHITE);
        btnStart.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnStart.setPreferredSize(new Dimension(250, 40));
        btnStart.setMaximumSize(new Dimension(250, 40));
        btnStart.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStart.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnStart.setFocusPainted(false);

        // cream butonul de games in progress
        JButton btnGamesProgress = new JButton("View Games In Progress");
        btnGamesProgress.setBackground(Color.DARK_GRAY);
        btnGamesProgress.setForeground(Color.LIGHT_GRAY);
        btnGamesProgress.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnGamesProgress.setPreferredSize(new Dimension(250, 40));
        btnGamesProgress.setMaximumSize(new Dimension(250, 40));
        btnGamesProgress.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnGamesProgress.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnGamesProgress.setFocusPainted(false);

        // cream butonul de logout
        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(Color.RED);
        btnLogout.setForeground(Color.BLACK);
        btnLogout.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnLogout.setPreferredSize(new Dimension(250, 40));
        btnLogout.setMaximumSize(new Dimension(250, 40));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogout.setFocusPainted(false);

        this.add(Box.createVerticalStrut(20));
        this.setBorder(BorderFactory.createEmptyBorder(0, 10, 100, 10));
        this.setOpaque(false);
        this.add(titlu);
        this.add(Box.createVerticalStrut(20));
        this.add(mesaj);
        this.add(Box.createVerticalStrut(15));
        this.add(btnStart);
        btnStart.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                parent.showChooseColor();
            }
        });
        this.add(Box.createVerticalStrut(5));
        this.add(btnGamesProgress);
        btnGamesProgress.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                parent.showGamesInProgress();
            }
        });
        this.add(Box.createVerticalStrut(5));
        this.add(btnLogout);
        btnLogout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                parent.showLogin();
            }
        });
    }
}
