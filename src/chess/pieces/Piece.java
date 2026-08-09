package chess.pieces;

import chess.core.Board;
import chess.core.Colors;
import chess.core.Position;

import chess.strategies.MoveStrategy;

import java.util.List;
public abstract class Piece implements ChessPiece {
    private Colors color;
    private Position position;

    // adaugam un camp privat care se ocupa de strategia de Moves
    private MoveStrategy moveStrategy;

    // setam getters pentru a obtine culoarea, pozitia si strategiile
    public Colors getColor() {
        return color;
    }

    public Position getPosition() {
        return position;
    }

    public MoveStrategy getMoveStrategy() {
        return moveStrategy;
    }

    // facem si setter pentru strategie, altfel nu putem crea instanta in constructorul fiecarei piese
    public void setMoveStrategy(MoveStrategy strategy) {
        this.moveStrategy = strategy;
    }

    // constructor pentru piesa
    public Piece(Colors color, Position position) {
        this.color = color;
        this.position = position;
    }

    // setter pentru pozitie
    public void setPosition(Position position) {
        this.position = position;
    }

    // creem o metoda publica pt MoveStrategy care sa apeleze piesele
    public List<Position> getPossibleMoves(Board board) {
        return moveStrategy.getPossibleMoves(board, this.position);
    }

    public boolean checkForCheck(Board board, Position kingPosition) {
        if (kingPosition == null) {
            return false;
        }
        // o piesa da sah Regelui daca pozitia Regelui se afla in lista de mutari posibile ale piesei curente
        List<Position> possibleMoves = getPossibleMoves(board);
        for (Position move : possibleMoves) {
            if (move.equals(kingPosition)) {
                return true;
            }
        }
        return false;
    }
    public abstract char type();
}

