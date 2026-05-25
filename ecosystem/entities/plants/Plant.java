package ecosystem.entities.plants;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Abstract base class for all plants. Plants grow each tick and can reproduce.
 * Unlike animals, plants do NOT lose 2 energy per tick - they gain energy instead.
 */

import ecosystem.entities.LivingEntity;
import ecosystem.interfaces.Consumable;
import ecosystem.interfaces.EdibleByHerbivore;
import ecosystem.interfaces.Reproducible;
import ecosystem.core.Position;
import ecosystem.core.Environment;

public abstract class Plant extends LivingEntity implements Consumable, EdibleByHerbivore, Reproducible {

    private int growthRate;
    private double reproductionChance;

    /**
     * @param p initial position
     * @param symbol display symbol
     * @param initialEnergy starting energy
     * @param maxEnergy maximum energy
     * @param growthRate energy gained per tick
     * @param reproductionChance chance to reproduce each tick
     */
    public Plant(Position p, char symbol, int initialEnergy, int maxEnergy, int growthRate, double reproductionChance) {
        super(p, symbol, initialEnergy, maxEnergy);
        this.growthRate = growthRate;
        this.reproductionChance = reproductionChance;
    }

    public int getGrowthRate() { return growthRate; }
    public double getReproductionChance() { return reproductionChance; }

    /**
     * Plants act: age+1, energy grows by growthRate (no energy decrease), then try to reproduce.
     * @param env the environment
     */
    @Override
    public void act(Environment env) {
        if (!isAlive()) return;
        setAge(getAge() + 1);
        // Plants gain energy - compensate for the -2 that LivingEntity.act would do
        // We call setEnergy directly to grow without losing energy
        int newEnergy = Math.min(getEnergy() + growthRate + 2, getMaxEnergy());
        setEnergy(newEnergy);
        reproduce(env);
    }

    /**
     * Returns current energy as nutrition value.
     * @return nutrition value
     */
    @Override
    public int getNutritionValue() {
        return this.getEnergy();
    }

    /**
     * Called when plant is eaten - sets alive to false.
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
    public boolean equals(Object o) { return super.equals(o); }

    @Override
    public int hashCode() { return super.hashCode(); }
}
