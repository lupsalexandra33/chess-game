package chess;

import java.util.*;

import chess.core.*;
import chess.core.exceptions.InvalidMoveException;
import chess.core.exceptions.InvalidCommandException;
import chess.core.exceptions.AccountAlreadyExsists;
import chess.core.exceptions.InvalidDataException;
import chess.data.ParsedData;
import chess.data.User;
import chess.pieces.Piece;
import chess.ui.MainFrame;

public class Main {
    // avem aici campurile din constructor, atribute specifice clasei Main
    private List<User> users;
    private Map<Integer, Game> existentGames;
    private User currentUser;
    // dispare scanner pt ca avem interfata grafica

    // creem un camp care ne va spune daca jocul nostru este activ sau s-a terminat
    private Game currentGame;

    // ii creem getter si setter pentru a putea fi accesat din alte clase
    public Game getCurrentGame() {
        return currentGame;
    }

    // supraincarcarea metodei pentru cele 2 situatii de joc
    public void setCurrentGame(int id) {
        this.currentGame = this.existentGames.get(id);
    }

    public void setCurrentGame(Game game) {
        this.currentGame = game;
    }

    // pentru Singleton, am creat un constructor privat
    private Main() {
        // constructor privat, nu facem nimic in el
        this.users = new ArrayList<>();
        this.existentGames = new HashMap<>();
        this.currentUser = null;
    }
    // creem clasa Singleton in care vom asigura ca obiectul de tip Main are o singura instantiere

    // creem instanta unica care initial va fi null
    // pana nu se deschide jocul, ea == null, dupa ce devine != null, nu se mai poate instantia alta
    private static Main MainInstance = null;

    public static Main getInstance() {
        if(MainInstance == null) {
            MainInstance = new Main(); // am realizat instantierea unica
        }
        return MainInstance;
    }

    // creem getters pentru atributele private, astfel le vom putea accesa in ParseData
    public List<User> getUsers() {
        return users;
    }

    public Map<Integer, Game> getExistentGames() {
        return existentGames;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    // creem setter pentru a adauga elemente in cadrul atributelor private pe care le-am accesat cu ajutorul getters
    public void setUsers(List<User> newUsers) {
        this.users = newUsers;
    }

    public void setExistentGames(Map<Integer, Game> existentGames) {
        this.existentGames = existentGames;
    }

    public void setUser(User user) {
        this.currentUser = user;
    }

    // functii legate de logare
    public User login(String email, String password) throws InvalidDataException {
        User searchingUser = null;
        for(User u : this.users) {
            if(u.getEmail().equals(email)) {
                searchingUser = u;
                break;
            }
        }

        if(searchingUser == null || !searchingUser.getPassword().equals(password))  {
            throw new InvalidDataException();
        }
        this.currentUser = searchingUser;
        return searchingUser;
    }

    public User newAccount(String email, String password) throws AccountAlreadyExsists {
        List<Game> games = new ArrayList<>();

        for(User u : this.users) {
            if(u.getEmail().equals(email)) {
                throw new AccountAlreadyExsists();
            }
        }
        User newUser = new User(email, password, 0, games);
        this.users.add(newUser);
        return newUser;
    }

    public void run() {
        ParsedData jsonData = new ParsedData();
        jsonData.read();
        MainFrame frame = new MainFrame("CHESS GAME POO");
    }

    public static void main(String[] args) {
        Main application = Main.getInstance();
        application.run();
    }
}