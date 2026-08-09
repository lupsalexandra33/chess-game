package chess.core.exceptions;

public class InvalidCommandException extends Exception {
    public InvalidCommandException () {
        super("Invalid command!");
    }
}
