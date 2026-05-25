package ecosystem.entities.animals;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Rabbit - herbivore prey. Moves randomly, eats plants, reproduces frequently.
 * Initial energy: 50, maxEnergy: 70. Symbol: 'R'.
 */

import ecosystem.core.Environment;
import ecosystem.core.Position;
import ecosystem.behaviors.RandomMovement;
import ecosystem.behaviors.HerbivoreBehavior;
import ecosystem.interfaces.Reproducible;
import java.util.Random;

public class Rabbit extends Animal implements Reproducible {

    private static final Random random = new Random();

    /**
     * @param pos initial position
     */
    public Rabbit(Position pos) {
        super(pos, 'R', 50, 70);
        this.movementStrategy = new RandomMovement();
        this.feedingBehavior = new HerbivoreBehavior();
    }

    /**
     * Reproduces if energy > 30 with 30% chance.
     * New rabbit spawns in adjacent free cell.
     * @param env the environment
     * @return true if reproduced successfully
     */
    @Override
    public boolean reproduce(Environment env) {
        if (this.getEnergy() > 30 && random.nextDouble() < 0.3) {
            Position babyPos = env.findEmptyPositionNear(this.getPosition());
            if (babyPos != null) {
                Rabbit baby = new Rabbit(babyPos);
                if (env.addEntity(baby)) {
                    this.setEnergy(this.getEnergy() - 20);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void act(Environment env) {
        if (!isAlive()) return;
        super.act(env);
        if (!isAlive()) return;
        reproduce(env);
    }

    @Override
    public String toString() {
        return "Rabbit " + getPosition() + " energy=" + getEnergy() + " alive=" + isAlive();
    }

    @Override
    public boolean equals(Object o) { return super.equals(o); }

    @Override
    public int hashCode() { return super.hashCode(); }
}
