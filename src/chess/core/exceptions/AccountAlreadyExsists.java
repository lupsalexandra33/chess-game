package chess.core.exceptions;

public class AccountAlreadyExsists extends Exception {
   public AccountAlreadyExsists() {
      super("You already have an account!");
   }
}