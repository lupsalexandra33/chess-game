package chess.ui;

import chess.core.exceptions.AccountAlreadyExsists;
import chess.data.User;
import chess.Main;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NewAccountPage extends JPanel {
    // atribut privat care sa ne faca conexiunea cu pagina principala
    private MainFrame parent;
    private JTextField emailField;
    private JPasswordField passField;

    public NewAccountPage(MainFrame parent) {
        this.parent = parent;
        this.emailField = new JTextField(20);
        this.passField = new JPasswordField(20);

        // adaugam aceasta linie pentru a ni se asigura ca elementele vor veni unul dupa celalalt
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // cream titlul si ii adaugam detaliile necesare
        JLabel titlu = new JLabel("Chess Master");

        titlu.setForeground(Color.LIGHT_GRAY);
        titlu.setFont(new Font("Georgia", Font.BOLD, 45));
        titlu.setAlignmentX(Component.CENTER_ALIGNMENT);
        // dedesubt adaugam un mesaj de Create New Account

        JLabel mesaj = new JLabel("Create New Account");
        mesaj.setForeground(Color.WHITE);
        mesaj.setFont(new Font("Georgia", Font.BOLD, 25));
        mesaj.setAlignmentX(Component.CENTER_ALIGNMENT);

        // cream mailul si ii adaugam detaliile necesare
        JTextField emailField = new JTextField(20);
        emailField.setPreferredSize(new Dimension(250, 35));
        emailField.setMaximumSize(new Dimension(250, 35));
        emailField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        emailField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // cream parola si ii adaugam detaliile necesare
        JPasswordField passField = new JPasswordField(20);
        passField.setPreferredSize(new Dimension(250, 35));
        passField.setMaximumSize(new Dimension(250, 35));
        passField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        passField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // cream butonul de login
        JButton btnLogin = new JButton("Create New Account");
        btnLogin.setBackground(Color.LIGHT_GRAY);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnLogin.setPreferredSize(new Dimension(250, 40));
        btnLogin.setMaximumSize(new Dimension(250, 40));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.setFocusPainted(false);

        // creem mesajul care ne intreaba daca are deja cont
        JLabel mesaj2 = new JLabel("Do you already have an account?");
        mesaj2.setForeground(Color.WHITE);
        mesaj2.setFont(new Font("Georgia", Font.BOLD, 15));
        mesaj2.setAlignmentX(Component.CENTER_ALIGNMENT);

        // cream butonul de new account
        JButton btnNewAccount = new JButton("Sign In");
        btnNewAccount.setBackground(Color.GREEN);
        btnNewAccount.setForeground(Color.WHITE);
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
        this.add(emailField);
        this.add(Box.createVerticalStrut(5));
        this.add(passField);
        this.add(Box.createVerticalStrut(10));
        this.add(btnLogin);
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String findEmail = emailField.getText();
                String findPass = new String(passField.getPassword());
                try {
                    Main.getInstance().newAccount(findEmail, findPass);

                    // daca am ajuns aici, inseamna ca am creat un cont nou
                    // pt a valida corectitudinea programului, o sa ma duc in login sa vedem daca merge
                    // stergem campurile de email si password
                    emailField.setText("");
                    passField.setText("");

                    parent.showLogin();
                } catch(AccountAlreadyExsists ex) {
                    JOptionPane.showMessageDialog(null, "You already have an account\nPlease sign in!", "Account already exists", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        this.add(Box.createVerticalStrut(20));
        this.add(mesaj2);
        this.add(Box.createVerticalStrut(10));
        this.add(btnNewAccount);
        btnNewAccount.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                parent.showLogin();
            }
        });
    }
}
