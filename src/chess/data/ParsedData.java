package chess.data;

import chess.core.*;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import chess.pieces.Piece;
import chess.core.ChessPair;
import chess.core.Player;
import chess.core.Board;
import chess.Main;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class ParsedData {

    public void read() {
        JSONParser parser = new JSONParser();
        try {
            JSONArray g = (JSONArray) parser.parse(new FileReader("input/games.json"));
            for (Object objectGames : g) {
                JSONObject authentificator = (JSONObject) objectGames;

                Long uncastedId = (Long) authentificator.get("id");
                int id = uncastedId.intValue();

                JSONArray players = (JSONArray) authentificator.get("players");
                List<Player> gamePlayers = new ArrayList<>();

                for (Object p : players) {
                    JSONObject player = (JSONObject) p;

                    String email = (String) player.get("email");

                    String playerColorString = (String) player.get("color");
                    Colors playerColor = Colors.valueOf(playerColorString.toUpperCase());

                    Player newPlayer = new Player(email, playerColor);
                    gamePlayers.add(newPlayer);
                }

                String currentPlayerColor = (String) authentificator.get("currentPlayerColor");
                int currentPlayerIndex = -1;
                if (currentPlayerColor != null) {
                    for (int i = 0; i < gamePlayers.size(); i++) {
                        if (gamePlayers.get(i).getPlayerColor().toString().equalsIgnoreCase(currentPlayerColor)) {
                            currentPlayerIndex = i;
                            break;
                        }
                    }
                }
                JSONArray board = (JSONArray) authentificator.get("board");
                List<ChessPair<Position, Piece>> chessPairs = new ArrayList<>();

                for (Object b : board) {
                    JSONObject boardElements = (JSONObject) b;

                    String typeStr = (String) boardElements.get("type");
                    char type = typeStr.charAt(0);

                    String pieceColorString = (String) boardElements.get("color");
                    Colors pieceColor = Colors.valueOf(pieceColorString.toUpperCase());

                    String position = (String) boardElements.get("position");
                    Position positionObject = new Position(position);

                    Piece pieceObject = PieceFactory.factoryJSON(type, pieceColor, positionObject);
                    ChessPair<Position, Piece> pair = new ChessPair<>(positionObject, pieceObject);
                    chessPairs.add(pair);
                }
                Board boardObject = new Board(chessPairs);

                JSONArray moves = (JSONArray) authentificator.get("moves");
                List<Move> moveHistory = new ArrayList<>();
                for (Object m : moves) {
                    JSONObject move = (JSONObject) m;

                    String playerColorString = (String) move.get("playerColor");
                    Colors playerColor = Colors.valueOf(playerColorString.toUpperCase());

                    String from = (String) move.get("from");
                    String to = (String) move.get("to");

                    Position positionFrom = new Position(from);
                    Position positionTo = new Position(to);

                    JSONObject capturedPiece = (JSONObject) move.get("captured");

                    Piece capturedPieceObject = null;
                    if (capturedPiece != null) {
                        String pieceType = (String) capturedPiece.get("type");
                        char type = pieceType.charAt(0);

                        String pieceColorString = (String) capturedPiece.get("color");
                        Colors pieceColor = Colors.valueOf(pieceColorString.toUpperCase());

                        capturedPieceObject = PieceFactory.factoryJSON(type, pieceColor, positionTo);
                    }
                    Move newMove = new Move(playerColor, positionFrom, positionTo, capturedPieceObject);
                    moveHistory.add(newMove);
                }

                Game newGame = new Game(id, boardObject, gamePlayers, moveHistory, currentPlayerIndex);
                Main.getInstance().getExistentGames().put(id, newGame);
            }
        }
        catch(FileNotFoundException e) {
            System.out.println("File not found.");
        }
        catch(IOException e) {
            System.out.println("Something went wrong.");
        }
        catch(ParseException pe) {
            System.out.println("Error while parsing file.");
        }
        try {
            JSONArray a = (JSONArray) parser.parse(new FileReader("input/accounts.json"));
            for(Object objectAccount : a) {
                JSONObject authentificator = (JSONObject) objectAccount;

                String email =  (String) authentificator.get("email");

                String password =  (String) authentificator.get("password");

                Long uncastedPoints  = (Long) authentificator.get("points");
                int points = uncastedPoints.intValue();

                JSONArray games = (JSONArray) authentificator.get("games");
                List<Game> gamesIds = new ArrayList<>();

                for(Object j: games) {
                    Long uncastedGameId = (Long) j;
                    Integer gameId = uncastedGameId.intValue();

                    Game existingGame = Main.getInstance().getExistentGames().get(gameId);
                    if (existingGame != null) {
                        gamesIds.add(existingGame);
                    }
                }
                User newUser = new User(email, password, points, gamesIds);
                Main.getInstance().getUsers().add(newUser);
            }
        }
        catch(FileNotFoundException e) {
            System.out.println("File not found.");
        }
        catch(IOException e) {
            System.out.println("Something went wrong.");
        }
        catch(ParseException pe) {
            System.out.println("Error while parsing file.");
        }
    }

    public void write() {
        JSONArray fa = new JSONArray();

        List<User> allUsers = Main.getInstance().getUsers();
        for(User currentUser : allUsers) {
            JSONObject userObject = new JSONObject();

            userObject.put("email", currentUser.getEmail());
            userObject.put("password", currentUser.getPassword());
            userObject.put("points", (long)currentUser.getPoints());

            JSONArray gamesArray = new JSONArray();
            for(Game game : currentUser.getActiveGames()) {
                int gameId = game.getId();
                gamesArray.add((long)gameId);
            }
            userObject.put("games", gamesArray);

            fa.add(userObject);
        }
        String JSONAccString = fa.toString();
        String filepathA = "input/accounts.json";

        try (FileWriter fwA = new FileWriter(filepathA)){
            fwA.write(JSONAccString);
        } catch (IOException e) {
            System.out.println("Error at writing file.");
        }

        JSONArray fg =  new JSONArray();
        Map<Integer, Game> existentGames = Main.getInstance().getExistentGames();
        for (Game games : existentGames.values()) {
            JSONObject gameObject = new JSONObject();

            gameObject.put("id", games.getId());

            JSONArray playersJSONArray = new JSONArray();
            List<Player> playersInGame = games.getPlayers();
            for(Player p : playersInGame) {
                JSONObject playerObject = new JSONObject();

                playerObject.put("email", p.getPlayerName());
                playerObject.put("color", p.getPlayerColor().toString());

                playersJSONArray.add(playerObject);
            }
            gameObject.put("players", playersJSONArray);

            int currentPlayerIndex = games.getIndexPlayer();
            String currentPlayerColor = null;
            if (currentPlayerIndex >= 0 && currentPlayerIndex < playersInGame.size()) {
                Player currentPlayer = playersInGame.get(currentPlayerIndex);
                currentPlayerColor = currentPlayer.getPlayerColor().toString();
            }
            gameObject.put("currentPlayerColor", currentPlayerColor);

            JSONArray board = new JSONArray();
            Set<ChessPair<Position, Piece>> chessPairs = games.getChessBoard().getChessPieces();
            for(ChessPair<Position, Piece> chessPair : chessPairs) {
                Position position = chessPair.getKey();
                Piece piece = chessPair.getValue();

                JSONObject boardObject = new JSONObject();
                boardObject.put("type", String.valueOf(piece.type()));
                boardObject.put("color", piece.getColor().toString());
                boardObject.put("position", position.toString());

                board.add(boardObject);
            }
            gameObject.put("board", board);

            JSONArray moves = new JSONArray();
            List<Move> moveHistory = games.getMoveHistory();
            for(Move m : moveHistory) {
                JSONObject moveObject = new JSONObject();
                moveObject.put("playerColor", m.getColorPlayerMove().toString());
                moveObject.put("from", m.getPositionFromPlayerMove().toString());
                moveObject.put("to", m.getPositionToPlayerMove().toString());

                Piece capturedPiece = m.getCapturedPiece();
                if(capturedPiece != null) {
                    JSONObject capturedPieceObject = new JSONObject();
                    capturedPieceObject.put("type", String.valueOf(capturedPiece.type()));
                    capturedPieceObject.put("color", capturedPiece.getColor().toString());

                    moveObject.put("captured", capturedPieceObject);
                }
                moves.add(moveObject);
            }
            gameObject.put("moves", moves);

            fg.add(gameObject);
        }
        String JSONGamesString = fg.toString();
        String filepathG = "input/games.json";

        try (FileWriter fwG = new FileWriter(filepathG)){
            fwG.write(JSONGamesString);
        } catch (IOException e) {
            System.out.println("Error at writing file.");
        }
    }
}
