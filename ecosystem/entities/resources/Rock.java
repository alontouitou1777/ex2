package ecosystem.entities.resources;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Rock - static entity that blocks movement.
 * No entity can enter a cell occupied by a Rock. Symbol: 'X'.
 */

import ecosystem.core.Position;

public class Rock extends Resource {

    private boolean blocksMovement;

    /**
     * @param p initial position
     */
    public Rock(Position p) {
        super(p, 'X');
        this.blocksMovement = true;
    }

    /**
     * @return true - rocks always block movement
     */
    public boolean isBlocksMovement() {
        return blocksMovement;
    }

    @Override
    public String toString() {
        return "Rock " + getPosition() + " blocksMovement=" + blocksMovement;
    }

    @Override
    public boolean equals(Object o) { return super.equals(o); }

    @Override
    public int hashCode() { return super.hashCode(); }
}
