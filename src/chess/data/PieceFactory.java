package chess.data;

import chess.core.Colors;
import chess.core.Position;
import chess.pieces.*;

public class PieceFactory {
    public static Piece factoryJSON (char letter, Colors color, Position position) {
        if(letter == 'B')
            return new Bishop(color, position);
        if(letter == 'K')
            return new King(color, position);
        if(letter == 'N')
            return new Knight(color, position);
        if(letter == 'P')
            return new Pawn(color, position);
        if(letter == 'Q')
            return new Queen(color, position);
        if(letter == 'R')
            return new Rook(color, position);
        return null;
    }

    public static Piece factoryInitialize(Colors color, char x, int y) {
        if((color == Colors.WHITE && ((x == 'A' && y == 1) || (x == 'H' && y == 1))) ||
                color == Colors.BLACK && ((x == 'A' && y == 8) || (x == 'H' && y == 8)))
            return new Rook(color, new Position(x, y));
        if((color == Colors.WHITE && ((x == 'B' && y == 1) || (x == 'G' && y == 1))) ||
                color == Colors.BLACK && ((x == 'B' && y == 8) || (x == 'G' && y == 8)))
            return new Knight(color, new Position(x, y));
        if((color == Colors.WHITE && ((x == 'C' && y == 1) || (x == 'F' && y == 1))) ||
                color == Colors.BLACK && ((x == 'C' && y == 8) || (x == 'F' && y == 8)))
            return new Bishop(color, new Position(x, y));
        if((color == Colors.WHITE && (x == 'D' && y == 1)) || (color == Colors.BLACK && (x == 'D' && y == 8)))
            return new Queen(color, new Position(x, y));
        if((color == Colors.WHITE && (x == 'E' && y == 1)) || (color == Colors.BLACK && (x == 'E' && y == 8)))
            return new King(color, new Position(x, y));
        if(y == 2 || y == 7)
            return new Pawn(color, new Position(x,y));
        return null;
    }

    public static Piece factoryPawn(char letter, Colors color, Position position) {
        if(letter == 'B')
            return new Bishop(color, position);
        if(letter == 'N')
            return new Knight(color, position);
        if(letter == 'Q')
            return new Queen(color, position);
        if(letter == 'R')
            return new Rook(color, position);
        return null;
    }

    public static String getNameForImage(char letter) {
        if(letter == 'B')
            return "bishop";
        if(letter == 'K')
            return "king";
        if(letter == 'N')
            return "knight";
        if(letter == 'P')
            return "pawn";
        if(letter == 'Q')
            return "queen";
        if(letter == 'R')
            return "rook";
        return null;
    }
}
