package chess.ui;

import chess.Main;
import chess.core.Colors;
import chess.core.Game;
import chess.core.Player;
import chess.observers.Logger;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChooseColor extends JPanel {
    private MainFrame parent;
    private Colors color;

    public ChooseColor(MainFrame parent) {
        this.parent = parent;

        // adaugam aceasta linie pentru a ni se asigura ca elementele vor veni unul dupa celalalt
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // cream titlul si ii adaugam detaliile necesare
        JLabel titlu = new JLabel("Chess Master");

        titlu.setForeground(Color.LIGHT_GRAY);
        titlu.setFont(new Font("Georgia", Font.BOLD, 45));
        titlu.setAlignmentX(Component.CENTER_ALIGNMENT);
        // dedesubt adaugam un mesaj de Welcome Back

        JLabel mesaj = new JLabel("Choose your color");
        mesaj.setForeground(Color.WHITE);
        mesaj.setFont(new Font("Georgia", Font.BOLD, 15));
        mesaj.setAlignmentX(Component.CENTER_ALIGNMENT);

        // cream butonul de white
        JButton btnStart = new JButton("White");
        btnStart.setBackground(Color.WHITE);
        btnStart.setForeground(Color.BLACK);
        btnStart.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnStart.setPreferredSize(new Dimension(250, 40));
        btnStart.setMaximumSize(new Dimension(250, 40));
        btnStart.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStart.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnStart.setFocusPainted(false);

        // cream butonul de black
        JButton btnGamesProgress = new JButton("Black");
        btnGamesProgress.setBackground(Color.BLACK);
        btnGamesProgress.setForeground(Color.WHITE);
        btnGamesProgress.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnGamesProgress.setPreferredSize(new Dimension(250, 40));
        btnGamesProgress.setMaximumSize(new Dimension(250, 40));
        btnGamesProgress.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnGamesProgress.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnGamesProgress.setFocusPainted(false);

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
                color = Colors.WHITE;

                Player p1 = new Player(Main.getInstance().getCurrentUser().getEmail(), Colors.WHITE);
                Player p2 = new Player("computer", Colors.BLACK);

                ChessTable table = parent.getChessTable();
                Game newGame = new Game(Main.getInstance().getExistentGames().size() + 1, p1, p2);
                Main.getInstance().getCurrentUser().addGame(newGame);

                Main.getInstance().setCurrentGame(newGame);
                Main.getInstance().getExistentGames().put(Main.getInstance().getExistentGames().size() + 1, newGame);

                newGame.addObserver(new Interface(parent));

                JTextArea logArea = parent.getChessTable().getLogArea();
                Logger gameLogger = new Logger(logArea, table);

                newGame.addObserver(gameLogger);
                parent.getChessTable().resetTableData();

                parent.showChessTable();
            }
        });
        this.add(Box.createVerticalStrut(5));
        this.add(btnGamesProgress);
        btnGamesProgress.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                color = Colors.BLACK;

                Player p1 = new Player(Main.getInstance().getCurrentUser().getEmail(), Colors.BLACK);
                Player p2 = new Player("computer", Colors.WHITE);
                ChessTable table = parent.getChessTable();

                Game newGame = new Game(Main.getInstance().getExistentGames().size() + 1, p1, p2);
                Main.getInstance().getCurrentUser().addGame(newGame);

                Main.getInstance().setCurrentGame(newGame);
                Main.getInstance().getExistentGames().put(Main.getInstance().getExistentGames().size() + 1, newGame);

                newGame.addObserver(new Interface(parent));

                JTextArea logArea = parent.getChessTable().getLogArea();
                Logger gameLogger = new Logger(logArea, table);

                newGame.addObserver(gameLogger);

                parent.getChessTable().resetTableData();
                parent.showChessTable();
            }
        });
    }
}
