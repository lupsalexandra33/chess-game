package chess.core;

public class Position implements Comparable<Position>{
    private char x;
    private int y;

    public Position(char x, int y) {
        this.x = x;
        this.y = y;
    }

    public char getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        else if (o == null || !(o instanceof Position)) return false;
        Position position = (Position) o;
        if(this.x == position.x && this.y == position.y) return true;
        else return false;
    }

    public Position(String boardPosition) {
        this(boardPosition.charAt(0),Integer.parseInt(boardPosition.substring(1)));
    }

    public String toString() {
        String res = String.valueOf(x) + y;
        return res;
    }

    @Override
    public int compareTo(Position position) {
        if(this.y >  position.y) return 1;
        else if(this.y < position.y) return -1;
        else if(this.x > position.x) return 1;
        else if(this.x < position.x) return -1;
        else return 0;
    }

    // functie de miscare prin tabla primind ca parametrii coordonate x si y
    public Position getPositionAtCoordinates(int x, int y) {
        int newXInt = this.getX() + x;

        char newX = (char) newXInt;
        int newY = this.getY() + y;

        // verificam daca coordonatele se incardeaza in parametrii tablei
        if (newX < 'A' || newX > 'H') {
            return null;
        } else if (newY < 1 || newY > 8) {
            return null;
        }

        return new Position(newX, newY);
    }
}
