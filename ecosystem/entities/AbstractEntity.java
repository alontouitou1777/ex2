package ecosystem.entities;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Base abstract class for all entities in the ecosystem.
 */

import ecosystem.core.Position;

public abstract class AbstractEntity {

    private Position position;
    private char symbol;
    private boolean alive = true;

    /**
     * @param pos the initial position
     * @param symbol the display symbol
     */
    public AbstractEntity(Position pos, char symbol) {
        this.position = pos;
        this.symbol = symbol;
    }

    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }
    public char getSymbol() { return symbol; }
    public boolean isAlive() { return alive; }

    /**
     * @param alive new alive state
     * @return true if set successfully
     */
    public boolean setAlive(boolean alive) { this.alive = alive; return true; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + position + " alive=" + alive;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AbstractEntity other = (AbstractEntity) o;
        return symbol == other.symbol && position.equals(other.position);
    }

    @Override
    public int hashCode() {
        return 31 * position.hashCode() + symbol;
    }
}
