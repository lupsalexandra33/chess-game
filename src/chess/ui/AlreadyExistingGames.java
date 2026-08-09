package chess.ui;

import chess.Main;
import chess.core.Game;
import chess.core.exceptions.InvalidDataException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AlreadyExistingGames extends JPanel {
    // atribut privat care sa ne faca conexiunea cu pagina principala
    private MainFrame parent;

    // cream un container privat pentru incarcarea jocurilor,
    // incat daca facem totul din constructor inca nu este incarcat user ul
    private JPanel containerJocuri;

    public AlreadyExistingGames(MainFrame parent) {
        this.parent = parent;

        // adaugam aceasta linie pentru a ni se asigura ca elementele vor veni unul dupa celalalt
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // cream titlul si ii adaugam detaliile necesare
        JLabel titlu = new JLabel("Chess Master");

        titlu.setForeground(Color.LIGHT_GRAY);
        titlu.setFont(new Font("Georgia", Font.BOLD, 45));
        titlu.setAlignmentX(Component.CENTER_ALIGNMENT);
        // dedesubt adaugam un mesaj de Games To Be Continued

        JLabel mesaj = new JLabel("Active Games");
        mesaj.setForeground(Color.WHITE);
        mesaj.setFont(new Font("Georgia", Font.BOLD, 25));
        mesaj.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.add(Box.createVerticalStrut(40));
        this.setBorder(BorderFactory.createEmptyBorder(0, 10, 100, 10));
        this.setOpaque(false);
        this.add(titlu);
        this.add(Box.createVerticalStrut(20));
        this.add(mesaj);
        this.add(Box.createVerticalStrut(15));

        // cream panoul in care adaugam butoanele
        containerJocuri = new JPanel();
        containerJocuri.setLayout(new BoxLayout(containerJocuri, BoxLayout.Y_AXIS));
        containerJocuri.setOpaque(false);
        this.add(containerJocuri);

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

        this.add(Box.createVerticalStrut(10));
        this.add(btnNewAccount);
        btnNewAccount.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                parent.showMainMenu();
            }
        });

    }

    public boolean checkIfThereAreGames() {
        if(Main.getInstance().getCurrentUser().getActiveGames().isEmpty()) {
            return false;
        }
        return true;
    }

    public void updateGamesList() {
        // stergem ce aveam inainte pt a nu avea duplicate
        containerJocuri.removeAll();

        // cream butonul de login
        for(Game g : Main.getInstance().getCurrentUser().getActiveGames()) {
            JButton btnLogin = new JButton("Game no. " + g.getId());
            btnLogin.setBackground(Color.LIGHT_GRAY);
            btnLogin.setForeground(Color.WHITE);
            btnLogin.setFont(new Font("SansSerif", Font.BOLD, 15));
            btnLogin.setPreferredSize(new Dimension(250, 40));
            btnLogin.setMaximumSize(new Dimension(250, 40));
            btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnLogin.setFocusPainted(false);
            containerJocuri.add(btnLogin);
            btnLogin.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    parent.showSavedGameMenu(g.getId());
                }
            });
            containerJocuri.add(Box.createVerticalStrut(5));
        }
        containerJocuri.revalidate();
        containerJocuri.repaint();
    }

    public void noGamesToShow() {
        // stergem ce aveam inainte pt a nu avea duplicate
        containerJocuri.removeAll();

        containerJocuri.add(Box.createVerticalStrut(10));
        JLabel nuExista = new JLabel("You don`t have any");
        nuExista.setForeground(Color.LIGHT_GRAY);
        nuExista.setFont(new Font("Georgia", Font.BOLD, 30));
        nuExista.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel nuExista1 = new JLabel("active games");
        nuExista1.setForeground(Color.LIGHT_GRAY);
        nuExista1.setFont(new Font("Georgia", Font.BOLD, 30));
        nuExista1.setAlignmentX(Component.CENTER_ALIGNMENT);

        containerJocuri.add(nuExista);
        containerJocuri.add(nuExista1);

        // cream butonul de start game
        containerJocuri.add(Box.createVerticalStrut(10));
        JButton btnStart = new JButton("Start New Game");
        btnStart.setBackground(Color.GREEN);
        btnStart.setForeground(Color.WHITE);
        btnStart.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnStart.setPreferredSize(new Dimension(250, 40));
        btnStart.setMaximumSize(new Dimension(250, 40));
        btnStart.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStart.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnStart.setFocusPainted(false);
        containerJocuri.add(btnStart);
        btnStart.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                parent.showChooseColor();
            }
        });
        containerJocuri.revalidate();
        containerJocuri.repaint();
    }
}
