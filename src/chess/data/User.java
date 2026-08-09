package chess.data;

import chess.core.Game;

import java.util.*;
public class User {
    private String email;
    private String password;
    private int points;
    private List<Game> activeGames;

    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
    }

    public List<Game> getActiveGames() {
        return activeGames;
    }

    public int getPoints() {
        return points;
    }
    public void setPoints(int points) {
        this.points = points;
    }

    public User(String email, String password, int points, List<Game> games) {
        this.email = email;
        this.password = password;
        this.points = points;
        this.activeGames = games;
    }

    public void addGame(Game game) {
        if (game != null && !activeGames.contains(game)) {
            this.activeGames.add(game);
        }
    }

    public void removeGame(Game game) {
        this.activeGames.remove(game);
    }

    public void applyFinalScore(int scoreChange) {
        this.points += scoreChange;
    }

}

