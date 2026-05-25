package ecosystem.entities;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Abstract class for static entities - do not move or consume energy (Rock, Water).
 */

import ecosystem.core.Position;

public abstract class StaticEntity extends AbstractEntity {

    /**
     * @param p initial position
     * @param symbol display symbol
     */
    public StaticEntity(Position p, char symbol) {
        super(p, symbol);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + getPosition() + " alive=" + isAlive();
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
