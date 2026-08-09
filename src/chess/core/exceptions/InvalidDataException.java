package chess.core.exceptions;

public class InvalidDataException extends Exception {
	public InvalidDataException() {
		super("Invalid email or password!");
	}
}