package ecosystem.entities.plants;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Flower - fast growing plant with high reproduction chance.
 * Initial energy: 20, maxEnergy: 70, growthRate: 5, reproductionChance: 20%.
 * Reproduces by creating 1-3 new Flowers in adjacent free cells (Manhattan distance up to 2). Symbol: 'F'.
 */

import ecosystem.core.Position;
import ecosystem.core.Environment;
import java.util.Random;

public class Flower extends Plant {

    private static final Random random = new Random();

    /**
     * @param p initial position
     */
    public Flower(Position p) {
        super(p, 'F', 20, 70, 5, 0.2);
    }

    /**
     * Reproduces with 20% chance - creates 1 to 3 new Flowers in adjacent free cells.
     * @param env the environment
     * @return true if at least one reproduced successfully
     */
    @Override
    public boolean reproduce(Environment env) {
        if (random.nextDouble() < getReproductionChance()) {
            int numBabies = random.nextInt(3) + 1;
            boolean success = false;
            for (int i = 0; i < numBabies; i++) {
                Position babyPos = env.findEmptyPositionNear(this.getPosition());
                if (babyPos != null) {
                    Flower baby = new Flower(babyPos);
                    if (env.addEntity(baby)) {
                        success = true;
                    }
                }
            }
            return success;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Flower " + getPosition() + " energy=" + getEnergy() + " alive=" + isAlive();
    }

    @Override
    public boolean equals(Object o) { return super.equals(o); }

    @Override
    public int hashCode() { return super.hashCode(); }
}
