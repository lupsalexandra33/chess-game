package chess.ui;

import chess.core.*;
import chess.Main;
import chess.core.exceptions.InvalidMoveException;
import chess.data.ParsedData;
import chess.data.User;
import chess.pieces.Piece;
import chess.core.Move;
import chess.strategies.CalculateChessScore;
import chess.strategies.ScoreStrategy;

import java.util.List;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static chess.data.PieceFactory.getNameForImage;

public class ChessTable extends JPanel{
    private final MainFrame parent;
    private JButton[][] chessBoardSquares = new JButton[8][8];
    private JPanel chessBoard;
    private Position selectedPosition = null;
    private JTextArea logArea;
    private JScrollPane logScrollPane;
    private JLabel playerCapturedLabel;
    private JLabel computerCapturedLabel;
    private String playerPiecesStr = "";
    private String computerPiecesStr = "";
    private JButton btnPoints;
    private JButton btnColor;

   public ChessTable(MainFrame parent) {
       this.parent = parent;
       this.setOpaque(true);
       this.setLayout(new BorderLayout(3, 3));
       this.setBorder(new EmptyBorder(20, 20, 20, 20));

       JToolBar tools = new JToolBar();
       tools.setFloatable(false);
       tools.setOpaque(false);
       this.add(tools, BorderLayout.NORTH);

       chessBoard = new JPanel(new GridLayout(0, 8));
       chessBoard.setBorder(new LineBorder(Color.BLACK));
       chessBoard.setOpaque(false);

       // am implementat functia de crearea a tablei si de umplere a ei
       createBoardSquares();
       fillBoard();

       JPanel boardWrapper = new JPanel(new GridBagLayout());
       boardWrapper.setOpaque(true);
       boardWrapper.setBackground(Color.LIGHT_GRAY);
       boardWrapper.add(chessBoard);

       this.add(boardWrapper, BorderLayout.CENTER);

       logArea = new JTextArea(10, 20);
       logArea.setBackground(Color.LIGHT_GRAY);
       logScrollPane = new JScrollPane(logArea);
       logArea.setOpaque(true);
       logScrollPane.setOpaque(true);
       this.add(logScrollPane, BorderLayout.EAST);

       // adaugam un panou si in partea stanga, acolo adaugam doua butoane
       JPanel leftPanel = new JPanel();
       leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

       // cream butonul de Save & exit
       JButton btnGamesProgress = new JButton("Save & exit");
       btnGamesProgress.setBackground(Color.DARK_GRAY);
       btnGamesProgress.setForeground(Color.LIGHT_GRAY);
       btnGamesProgress.setFont(new Font("SansSerif", Font.BOLD, 15));
       btnGamesProgress.setPreferredSize(new Dimension(250, 40));
       btnGamesProgress.setMaximumSize(new Dimension(250, 40));
       btnGamesProgress.setCursor(new Cursor(Cursor.HAND_CURSOR));
       btnGamesProgress.setAlignmentX(Component.CENTER_ALIGNMENT);
       btnGamesProgress.setFocusPainted(false);

       // cream butonul de Resign
       JButton btnLogout = new JButton("Resign");
       btnLogout.setBackground(Color.RED);
       btnLogout.setForeground(Color.BLACK);
       btnLogout.setFont(new Font("SansSerif", Font.BOLD, 15));
       btnLogout.setPreferredSize(new Dimension(250, 40));
       btnLogout.setMaximumSize(new Dimension(250, 40));
       btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
       btnLogout.setAlignmentX(Component.CENTER_ALIGNMENT);
       btnLogout.setFocusPainted(false);

       // cream butonul de total points
       this.btnPoints = new JButton("Total points: -");
       btnPoints.setBackground(Color.RED);
       btnPoints.setForeground(Color.BLACK);
       btnPoints.setFont(new Font("SansSerif", Font.BOLD, 15));
       btnPoints.setPreferredSize(new Dimension(250, 40));
       btnPoints.setMaximumSize(new Dimension(250, 40));
       btnPoints.setCursor(new Cursor(Cursor.HAND_CURSOR));
       btnPoints.setAlignmentX(Component.CENTER_ALIGNMENT);
       btnPoints.setFocusPainted(false);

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

       // cream butonul de color
       this.btnColor = new JButton("Your color: -");
       btnColor.setBackground(Color.ORANGE);
       btnColor.setForeground(Color.DARK_GRAY);
       btnColor.setFont(new Font("SansSerif", Font.BOLD, 15));
       btnColor.setPreferredSize(new Dimension(250, 40));
       btnColor.setMaximumSize(new Dimension(250, 40));
       btnColor.setCursor(new Cursor(Cursor.HAND_CURSOR));
       btnColor.setAlignmentX(Component.CENTER_ALIGNMENT);
       btnColor.setFocusPainted(false);

       leftPanel.add(btnGamesProgress);
       btnGamesProgress.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
               Game currentGame = Main.getInstance().getCurrentGame();
               User currentUser = Main.getInstance().getCurrentUser();

               // verificam daca jocul exista deja in lista
               boolean exists = false;
               for (Game g : currentUser.getActiveGames()) {
                   if (g.getId() == currentGame.getId()) {
                       exists = true;
                       break;
                   }
               }
               // daca e joc nou il adaugam in lista sa de jocuri
               if (!exists) {
                   currentUser.getActiveGames().add(currentGame);
                   //
//                   Main.getInstance().getExistentGames().put(currentGame.getId(), currentGame);
               }

               // salvam datele pe disk
               new chess.data.ParsedData().write();
               parent.showMainMenu();
           }
       });
       leftPanel.add(Box.createVerticalStrut(5));
       leftPanel.add(btnLogout);
       btnLogout.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
               Game currentGame = Main.getInstance().getCurrentGame();
               User currentUser = Main.getInstance().getCurrentUser(); // Avem nevoie de user pentru scorul total

               if (currentGame != null && currentUser != null) {
                   int puncteCapturi = currentGame.getMatchScore();

                   ScoreStrategy scorer = new CalculateChessScore();
                   int resignPenalty = scorer.getFinishedGameScore(GameResult.PLAYER1_RESIGN);

                   // 3. Scorul final al acestui meci este suma lor
                   int matchScore = puncteCapturi + resignPenalty;

                   // adaugam scorul final la user
                   currentUser.applyFinalScore(matchScore);

                   // scoatem jocul din lista
                   currentUser.removeGame(currentGame);
                   Main.getInstance().getExistentGames().remove(currentGame.getId());

                   // salvam pe disk
                   new ParsedData().write();

                   // trimitem toate informatiile catre pagina finala
                   parent.showFinalPage(GameResult.PLAYER1_RESIGN, matchScore, currentUser.getPoints());
               }
           }
       });
       leftPanel.add(Box.createVerticalStrut(5));
       leftPanel.add(btnPoints);

       leftPanel.add(Box.createVerticalStrut(5));
       leftPanel.add(btnNewAccount);
       btnNewAccount.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
               parent.showMainMenu();
           }
       });
       leftPanel.add(Box.createVerticalStrut(5));
       leftPanel.add(btnColor);

       playerCapturedLabel = new JLabel("Your Captured: ");
       playerCapturedLabel.setForeground(Color.BLACK);
       playerCapturedLabel.setFont(new Font("SansSerif", Font.BOLD, 15));

       computerCapturedLabel = new JLabel("Computer Captured: ");
       computerCapturedLabel.setForeground(Color.BLACK);
       computerCapturedLabel.setFont(new Font("SansSerif", Font.BOLD, 15));

       leftPanel.add(Box.createVerticalStrut(20));
       leftPanel.add(playerCapturedLabel);
       leftPanel.add(Box.createVerticalStrut(10));
       leftPanel.add(computerCapturedLabel);

       this.add(leftPanel, BorderLayout.WEST);
       updateTableInfo();
   }

    public void createBoardSquares() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                JButton b = new JButton();
                b.setPreferredSize(new Dimension(90, 90));

                if ((r + c) % 2 == 0) b.setBackground(Color.WHITE);
                else b.setBackground(Color.BLACK);

                // avem nevoie de aceste copii 'final' pentru ca ActionListener-ul sa știe exact ce buton a fost apasat
                final int currentRow = r;
                final int currentCol = c;

                b.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // calculam coordonatele
                        char chessX = (char) ('A' + currentCol);
                        int chessY = 8 - currentRow;

                        Position clickedPos = new Position(chessX, chessY);

                        Game game = Main.getInstance().getCurrentGame();
                        Board board = game.getChessBoard();
                        Player currentTurnPlayer = game.getCurrentPlayer();

                        if (selectedPosition == null) {
                            Piece p = board.getPieceAt(clickedPos);
                            if (p != null && p.getColor() == currentTurnPlayer.getPlayerColor()) {
                                selectedPosition = clickedPos;
                                highlightMoves(p, board);
                            } else if (p != null) {
                                // daca alegem o piesa care nu ne apartine
                                JOptionPane.showMessageDialog(parent, "This is not your piece!\nPlease select one of your pieces.", "Invalid Selection",
                                        JOptionPane.WARNING_MESSAGE);
                            }
                        } else if (selectedPosition.equals(clickedPos)) {
                            selectedPosition = null;
                            resetBoardColors();
                        } else {
                            try {
                                Piece piesaDeCapturat = board.getPieceAt(clickedPos);
                                if (piesaDeCapturat != null) {
                                    ScoreStrategy scorer = new CalculateChessScore();
                                    int p = scorer.getScoreAtCapture(piesaDeCapturat);
                                    Main.getInstance().getCurrentGame().addMatchPoints(p);
                                    updateTableInfo();
                                }
                                // mutam
                                board.movePiece(selectedPosition, clickedPos);
                                game.addMove(currentTurnPlayer, selectedPosition, clickedPos, piesaDeCapturat);

                                selectedPosition = null;
                                resetBoardColors();
                                game.switchPlayer();
                                displayPieces();
                                if (game.isCurrentPlayerInCheck() && !game.checkForCheckMate()) {
                                    JOptionPane.showMessageDialog(parent, "You are in check!", "Warning", JOptionPane.WARNING_MESSAGE);
                                }
                            } catch (InvalidMoveException ex) {
                                selectedPosition = null;
                                resetBoardColors();
                            }
                    }
                    }
                });
                chessBoardSquares[r][c] = b;
            }
        }
    }

    public void highlightMoves(Piece p, Board b) {
        resetBoardColors();
        java.util.List<Position> possibleMoves = p.getPossibleMoves(b);
        for (Position pos : possibleMoves) {
            int c = pos.getX() - 'A';
            int r = 8 - pos.getY();
            if (r >= 0 && r < 8 && c >= 0 && c < 8) {
                chessBoardSquares[r][c].setBackground(Color.PINK);
            }
        }
    }

    public void fillBoard() {
        chessBoard.removeAll();
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                chessBoard.add(chessBoardSquares[r][c]);
            }
        }
    }

    public void resetBoardColors() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if ((r + c) % 2 == 0) {
                    chessBoardSquares[r][c].setBackground(Color.WHITE);
                } else {
                    chessBoardSquares[r][c].setBackground(Color.BLACK);
                }
            }
        }
    }

   public void displayPieces() {
       // curatam butoanele inainte de mutare
       for(int r=0; r<8; r++)
           for(int c=0; c<8; c++)
               chessBoardSquares[r][c].setIcon(null);

       for(ChessPair<Position, Piece> cp : Main.getInstance().getCurrentGame().getChessBoard().getChessPieces()) {
           Position pos = cp.getKey();
           Piece piesa = cp.getValue();

           int c = pos.getX() - 'A';
           int r = 8 - pos.getY();

           // aflam piesa pe care o cautam pt poza
           String poza = getPieceName(piesa);

           ImageIcon icon;
           if(piesa.getColor() == Colors.WHITE) {
               icon = new ImageIcon("input/whitePieces/" + poza);
           } else {
               icon = new ImageIcon("input/blackPieces/" + poza);
           }

           Image img = icon.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
           chessBoardSquares[r][c].setIcon(new ImageIcon(img));
       }
   }

   public String getPieceName(Piece piece) {
       // am adaugat piesele in fisiere de forma culoare + tip

       // extragem culoarea pt a stii ce imagine ii atribuim
       String culoare = null;
       if(piece.getColor() == Colors.WHITE) {
           culoare = "white";
       } else {
           culoare = "black";
       }

       // extragem tipul pt a stii ce imagine ii atribuim
       String piesa = getNameForImage(piece.type());
       return culoare + piesa + ".png";
   }

    public JTextArea getLogArea() {
        return this.logArea;
    }

    public void resetTableData() {
        this.playerPiecesStr = "";
        this.computerPiecesStr = "";

        this.playerCapturedLabel.setText("Your Captured: ");
        this.computerCapturedLabel.setText("Computer Captured: ");

        if (this.logArea != null) {
            this.logArea.setText("");
        }
    }

    public void populateLogFromHistory(List<Move> history) {
        this.resetTableData();

        if (history == null || history.isEmpty()) {
            this.logArea.setText("--- Joc Nou ---\n");
            return;
        }

        StringBuilder sb = new StringBuilder();

        for (Move move : history) {
            // creem mesajul
            String logLine = move.getPositionFromPlayerMove() +
                    " -> " + move.getPositionToPlayerMove();
            sb.append(logLine).append("\n");

            Piece captured = move.getCapturedPiece();
            if (captured != null) {
                this.updateCapturedIcons(captured);
            }
        }
        this.logArea.setText(sb.toString());
    }

    public void updateCapturedIcons(Piece capturedPiece) {
        char litera = capturedPiece.type();
        // luam culoarea jucatorului om
        Colors playerColor = Main.getInstance().getCurrentGame().getPlayers().get(0).getPlayerColor();

        if (capturedPiece.getColor() != playerColor) {
            playerPiecesStr += litera + " ";
            playerCapturedLabel.setText("Your Captured Pieces: " + playerPiecesStr);
        } else {
            // piesa a fost capturata de calculator
            computerPiecesStr += litera + " ";
            computerCapturedLabel.setText("Computer Captured Pieces: " + computerPiecesStr);
        }
    }

    public void updateTableInfo() {
        User user = Main.getInstance().getCurrentUser();
        Game game = Main.getInstance().getCurrentGame();

        if (user != null && game != null) {
            btnPoints.setText("Match Score: " + game.getMatchScore());

            Colors color = game.getPlayers().get(0).getPlayerColor();
            btnColor.setText("Your color: " + color);

            // Schimbăm culorile butonului pentru feedback vizual
            if (color == Colors.WHITE) {
                btnColor.setBackground(Color.WHITE);
                btnColor.setForeground(Color.BLACK);
            } else {
                btnColor.setBackground(Color.BLACK);
                btnColor.setForeground(Color.WHITE);
            }
        }
    }
}