package ecosystem.entities;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Abstract class for all living entities - animals and plants.
 * Each tick: age increases by 1, energy decreases by 2. If energy <= 0, entity dies.
 */

import ecosystem.core.Environment;
import ecosystem.core.Position;
import ecosystem.interfaces.Actable;

public abstract class LivingEntity extends AbstractEntity implements Actable {

    private int age;
    private int energy;
    private int maxEnergy;

    /**
     * @param p initial position
     * @param symbol display symbol
     * @param initialEnergy starting energy
     * @param maxEnergy maximum energy cap
     */
    public LivingEntity(Position p, char symbol, int initialEnergy, int maxEnergy) {
        super(p, symbol);
        this.age = 0;
        this.energy = initialEnergy;
        this.maxEnergy = maxEnergy;
    }

    public int getAge() { return age; }

    /**
     * @param age new age value
     * @return true if valid
     */
    public boolean setAge(int age) {
        if (age < 0) return false;
        this.age = age;
        return true;
    }

    public int getEnergy() { return energy; }

    /**
     * Sets energy, clamped between 0 and maxEnergy.
     * @param energy new energy value
     * @return true always
     */
    public boolean setEnergy(int energy) {
        if (energy > maxEnergy) this.energy = maxEnergy;
        else if (energy < 0) this.energy = 0;
        else this.energy = energy;
        return true;
    }

    public int getMaxEnergy() { return maxEnergy; }

    /**
     * Base act: increases age by 1, decreases energy by 2.
     * If energy reaches 0, entity dies.
     * @param env the environment
     */
    @Override
    public void act(Environment env) {
        this.age++;
        this.energy -= 2;
        if (this.energy <= 0) {
            this.energy = 0;
            this.setAlive(false);
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + getPosition() + " energy=" + energy + " alive=" + isAlive();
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
