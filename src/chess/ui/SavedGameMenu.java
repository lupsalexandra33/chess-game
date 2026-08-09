package chess.ui;

import chess.Main;
import chess.core.Game;
import chess.core.Player;
import chess.observers.Logger;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SavedGameMenu extends JPanel {
    private MainFrame parent;

    public SavedGameMenu(MainFrame parent, int id) {
        this.parent = parent;

        // adaugam aceasta linie pentru a ni se asigura ca elementele vor veni unul dupa celalalt
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // cream titlul si ii adaugam detaliile necesare
        JLabel titlu = new JLabel("Chess Master");

        titlu.setForeground(Color.LIGHT_GRAY);
        titlu.setFont(new Font("Georgia", Font.BOLD, 45));
        titlu.setAlignmentX(Component.CENTER_ALIGNMENT);
        // dedesubt adaugam un mesaj de Welcome Back

        JLabel mesaj = new JLabel("Game Information");
        mesaj.setForeground(Color.WHITE);
        mesaj.setFont(new Font("Georgia", Font.BOLD, 15));
        mesaj.setAlignmentX(Component.CENTER_ALIGNMENT);

        // cream butonul de resume game
        JButton btnStart = new JButton("Resume Game");
        btnStart.setBackground(Color.GREEN);
        btnStart.setForeground(Color.WHITE);
        btnStart.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnStart.setPreferredSize(new Dimension(250, 40));
        btnStart.setMaximumSize(new Dimension(250, 40));
        btnStart.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStart.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnStart.setFocusPainted(false);

        // cream butonul de games details
        JButton btnGamesProgress = new JButton("View Games Details");
        btnGamesProgress.setBackground(Color.DARK_GRAY);
        btnGamesProgress.setForeground(Color.LIGHT_GRAY);
        btnGamesProgress.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnGamesProgress.setPreferredSize(new Dimension(250, 40));
        btnGamesProgress.setMaximumSize(new Dimension(250, 40));
        btnGamesProgress.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnGamesProgress.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnGamesProgress.setFocusPainted(false);

        // cream butonul de back to main menu
        JButton btnNewAccount = new JButton("Main Menu");
        btnNewAccount.setBackground(Color.ORANGE);
        btnNewAccount.setForeground(Color.DARK_GRAY);
        btnNewAccount.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnNewAccount.setPreferredSize(new Dimension(250, 40));
        btnNewAccount.setMaximumSize(new Dimension(250, 40));
        btnNewAccount.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnNewAccount.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnNewAccount.setFocusPainted(false);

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
                Game currentGame = Main.getInstance().getExistentGames().get(id);
                if (currentGame != null) {
                    Main.getInstance().setCurrentGame(currentGame);
                    ChessTable table = parent.getChessTable();

                    table.populateLogFromHistory(currentGame.getMoveHistory());

                    parent.showChessTable();
                    currentGame.clearObservers();

                    Interface computerInterface = new Interface(parent);

                    currentGame.addObserver(computerInterface);
                    currentGame.addObserver(new Logger(table.getLogArea(), table));

                    Player currentPlayer = currentGame.getCurrentPlayer();
                    if (currentPlayer.getPlayerName().equals("computer")) {
                        computerInterface.onPlayerSwitch(currentPlayer);
                    }
                }
            }
        });
        this.add(Box.createVerticalStrut(5));
        this.add(btnGamesProgress);
        btnGamesProgress.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Game selectedGame = Main.getInstance().getExistentGames().get(id);

                if (selectedGame != null) {
                    new DisplayGameInformation(parent, selectedGame);
                }
            }
        });
        this.add(Box.createVerticalStrut(5));
        this.add(btnNewAccount);
        btnNewAccount.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                parent.showMainMenu();
            }
        });
    }
}