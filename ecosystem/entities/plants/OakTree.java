package ecosystem.entities.plants;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description OakTree - slow growing tree with low reproduction chance.
 * Initial energy: 80, maxEnergy: 120, growthRate: 2, reproductionChance: 5%.
 * Reproduces by creating a new OakTree in adjacent cell. Symbol: 'T'.
 */

import ecosystem.core.Position;
import ecosystem.core.Environment;
import java.util.Random;

public class OakTree extends Plant {

    private static final Random rand = new Random();

    /**
     * @param p initial position
     */
    public OakTree(Position p) {
        super(p, 'T', 80, 120, 2, 0.05);
    }

    /**
     * Reproduces with 5% chance - creates new OakTree in adjacent free cell (Manhattan distance 1).
     * @param env the environment
     * @return true if reproduced successfully
     */
    @Override
    public boolean reproduce(Environment env) {
        if (rand.nextDouble() < getReproductionChance()) {
            Position p = env.findEmptyPositionNear(getPosition());
            if (p != null) {
                OakTree baby = new OakTree(p);
                return env.addEntity(baby);
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "OakTree " + getPosition() + " energy=" + getEnergy() + " alive=" + isAlive();
    }

    @Override
    public boolean equals(Object o) { return super.equals(o); }

    @Override
    public int hashCode() { return super.hashCode(); }
}
