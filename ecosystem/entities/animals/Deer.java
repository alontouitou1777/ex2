package ecosystem.entities.animals;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Deer - herbivore prey. Escapes from predators and eats plants.
 * Initial energy: 70, maxEnergy: 100. Symbol: 'D'.
 */

import ecosystem.core.Environment;
import ecosystem.core.Position;
import ecosystem.behaviors.EscapeMovement;
import ecosystem.behaviors.HerbivoreBehavior;
import ecosystem.interfaces.Reproducible;
import java.util.Random;

public class Deer extends Animal implements Reproducible {

    private static final Random random = new Random();

    /**
     * @param p initial position
     */
    public Deer(Position p) {
        super(p, 'D', 70, 100);
        this.movementStrategy = new EscapeMovement();
        this.feedingBehavior = new HerbivoreBehavior();
    }

    /**
     * Reproduces if energy > 100 with 20% chance.
     * @param env the environment
     * @return true if reproduced successfully
     */
    @Override
    public boolean reproduce(Environment env) {
        if (this.getEnergy() > 100 && random.nextDouble() < 0.2) {
            Position babyPos = env.findEmptyPositionNear(this.getPosition());
            if (babyPos != null) {
                Deer baby = new Deer(babyPos);
                if (env.addEntity(baby)) {
                    this.setEnergy(this.getEnergy() - 60);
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
        return "Deer " + getPosition() + " energy=" + getEnergy() + " alive=" + isAlive();
    }

    @Override
    public boolean equals(Object o) { return super.equals(o); }

    @Override
    public int hashCode() { return super.hashCode(); }
}
