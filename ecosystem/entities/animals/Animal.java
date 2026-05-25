package ecosystem.entities.animals;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Abstract base class for all animals. Handles movement, eating, sensing and reproduction via delegation.
 */

import ecosystem.core.Environment;
import ecosystem.core.Position;
import ecosystem.entities.AbstractEntity;
import ecosystem.entities.LivingEntity;
import ecosystem.behaviors.MovementStrategy;
import ecosystem.behaviors.FeedingBehavior;
import ecosystem.interfaces.Movable;
import ecosystem.interfaces.Eater;
import ecosystem.interfaces.Sensory;
import ecosystem.interfaces.EdibleByCarnivore;
import ecosystem.interfaces.Consumable;
import java.util.List;

public abstract class Animal extends LivingEntity implements Movable, Eater, Sensory, EdibleByCarnivore {

    protected int visionRange = 2;
    protected MovementStrategy movementStrategy;
    protected FeedingBehavior feedingBehavior;

    /**
     * @param pos initial position
     * @param symbol display symbol
     * @param initialEnergy starting energy
     * @param maxEnergy maximum energy
     */
    public Animal(Position pos, char symbol, int initialEnergy, int maxEnergy) {
        super(pos, symbol, initialEnergy, maxEnergy);
    }

    /**
     * Each tick: super.act (age+1, energy-2), sense, move, eat.
     * @param env the environment
     */
    @Override
    public void act(Environment env) {
        if (!isAlive()) return;
        super.act(env);
        if (!isAlive()) return;

        List<AbstractEntity> nearby = sense(env);
        move(env);
        eat(nearby);
    }

    /**
     * Returns list of entities within visionRange (Manhattan distance).
     * @param env the environment
     * @return list of nearby entities
     */
    @Override
    public List<AbstractEntity> sense(Environment env) {
        return env.getNearbyEntities(this.getPosition());
    }

    /**
     * Delegates movement to movementStrategy.
     * @param env the environment
     * @return true if moved successfully
     */
    @Override
    public boolean move(Environment env) {
        if (movementStrategy != null) {
            movementStrategy.move(env, this);
            return true;
        }
        return false;
    }

    /**
     * Delegates eating to feedingBehavior.
     * @param nearby list of nearby entities
     */
    public void eat(List<AbstractEntity> nearby) {
        if (feedingBehavior != null && !nearby.isEmpty()) {
            feedingBehavior.eat(this, nearby);
        }
    }

    /**
     * Required by Eater interface.
     * @param target the consumable target
     * @return false by default
     */
    @Override
    public boolean eat(Consumable target) {
        return false;
    }

    /**
     * Returns 80% of current energy as nutrition value.
     * @return nutrition value
     */
    @Override
    public int getNutritionValue() {
        return (int) (this.getEnergy() * 0.8);
    }

    /**
     * Called when this animal is eaten - sets alive to false.
     */
    @Override
    public void onConsumed() {
        this.setAlive(false);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + getPosition() + " energy=" + getEnergy() + " alive=" + isAlive();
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
