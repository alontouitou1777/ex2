package ecosystem.entities.resources;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Abstract base class for all resources (Rock, Water).
 * Resources are static entities that do not move or change over time.
 */

import ecosystem.entities.StaticEntity;
import ecosystem.core.Position;

public abstract class Resource extends StaticEntity {

    /**
     * @param p initial position
     * @param symbol display symbol
     */
    public Resource(Position p, char symbol) {
        super(p, symbol);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + getPosition();
    }

    @Override
    public boolean equals(Object o) { return super.equals(o); }

    @Override
    public int hashCode() { return super.hashCode(); }
}
