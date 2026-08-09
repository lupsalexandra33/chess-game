package chess.ui;

import chess.Main;
import chess.core.GameResult;
import chess.data.ParsedData;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    // implementam un cardLayout pentru a stii ce pagina vine prima
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);
    private AlreadyExistingGames gamesInProgress;
    private ChessTable chessTable;

    public MainFrame(String text) {
        super(text);

        // setam sa putem inchide fereastra
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1024, 700));

        // folosim BorderLayout
        setLayout(new BorderLayout());

        // adaugam imaginea de fundal
        BackgroundImage imagine = new BackgroundImage("input/fundal_pisici.jpeg");
        setContentPane(imagine);

        mainPanel.setBorder(null);
        mainPanel.setOpaque(false);

        // initializam pagina gamesInProgress si aia de GhessTable
        gamesInProgress = new AlreadyExistingGames(this);
        chessTable = new ChessTable(this);

        // adaugam pagina de login si de new account
        mainPanel.add(new LoginPage(this), "LOGIN");
        mainPanel.add(new NewAccountPage(this), "REGISTER");
        mainPanel.add(new PrincipalMenu(this), "MAIN MENU");
        mainPanel.add(gamesInProgress, "GAMES IN PROGRESS");
        mainPanel.add(chessTable, "CHESS MATCH");
        mainPanel.add(new ChooseColor(this), "PICK COLOR");

        this.add(mainPanel);
        this.setVisible(true);
    }

    // getter pt a apela tabla
    public ChessTable getChessTable() {
        return this.chessTable;
    }

    // metoda pe care o apelam pt login
    public void showRegister() {
        cardLayout.show(mainPanel, "REGISTER");
    }

    // metoda pe care o apelam pt new account
    public void showLogin() {
        cardLayout.show(mainPanel, "LOGIN");
    }

    // metoda pe care o apelam pentru main menu
    public void showMainMenu() {
        cardLayout.show(mainPanel, "MAIN MENU");
    }

    // metoda pe care o apelam pentru games in progress
    public void showGamesInProgress() {
        boolean result = gamesInProgress.checkIfThereAreGames();
        if(result == true) {
            // inseamna ca avem jocuri
            gamesInProgress.updateGamesList();
        } else {
            gamesInProgress.noGamesToShow();
        }
        cardLayout.show(mainPanel, "GAMES IN PROGRESS");
    }

    // metoda pe care o apelam pentru incepere joc
    public void showChessTable() {
        chessTable.displayPieces();
        cardLayout.show(mainPanel, "CHESS MATCH");
    }

    // metoda pe care o alegem pentru a alege culoarea
    public void showChooseColor() {
        cardLayout.show(mainPanel, "PICK COLOR");
    }

    // metoda pe care o apelam pentru a deschide meniul unui joc salvat
    public void showSavedGameMenu(int id) {
        SavedGameMenu menuDetaliat = new SavedGameMenu(this, id);
        mainPanel.add(menuDetaliat, "GAME DETAILS");
        cardLayout.show(mainPanel, "GAME DETAILS");
    }

    public void showFinalPage(GameResult result, int matchScore, int totalScore) {
        FinalPage finalPage = new FinalPage(this, result, matchScore, totalScore);

        mainPanel.add(finalPage, "FINAL_SCREEN");
        cardLayout.show(mainPanel, "FINAL_SCREEN");
    }
}