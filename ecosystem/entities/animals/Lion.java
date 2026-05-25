package ecosystem.entities.animals;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Lion - carnivore predator. Chases and eats other animals.
 * Initial energy: 100, maxEnergy: 150. Symbol: 'L'.
 */

import ecosystem.core.Environment;
import ecosystem.core.Position;
import ecosystem.behaviors.ChaseMovement;
import ecosystem.behaviors.CarnivoreBehavior;
import ecosystem.interfaces.Reproducible;
import java.util.Random;

public class Lion extends Animal implements Reproducible {

    private static final Random random = new Random();

    /**
     * @param p initial position
     */
    public Lion(Position p) {
        super(p, 'L', 100, 150);
        this.movementStrategy = new ChaseMovement();
        this.feedingBehavior = new CarnivoreBehavior();
    }

    /**
     * Reproduces if energy > 120 with 10% chance.
     * @param env the environment
     * @return true if reproduced successfully
     */
    @Override
    public boolean reproduce(Environment env) {
        if (this.getEnergy() > 120 && random.nextDouble() < 0.1) {
            Position babyPos = env.findEmptyPositionNear(this.getPosition());
            if (babyPos != null) {
                Lion baby = new Lion(babyPos);
                if (env.addEntity(baby)) {
                    this.setEnergy(this.getEnergy() - 100);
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
        return "Lion " + getPosition() + " energy=" + getEnergy() + " alive=" + isAlive();
    }

    @Override
    public boolean equals(Object o) { return super.equals(o); }

    @Override
    public int hashCode() { return super.hashCode(); }
}
