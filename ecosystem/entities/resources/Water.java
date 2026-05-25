package ecosystem.entities.resources;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Water - static consumable resource. When consumed by an animal, fills its energy to maximum.
 * Water does not disappear after being consumed. Symbol: 'W'.
 */

import ecosystem.core.Position;
import ecosystem.interfaces.Consumable;

public class Water extends Resource implements Consumable {

    /**
     * @param p initial position
     */
    public Water(Position p) {
        super(p, 'W');
    }

    /**
     * @return 100 nutrition value - fills animal energy to max
     */
    @Override
    public int getNutritionValue() {
        return 100;
    }

    /**
     * Water does not disappear when consumed.
     */
    @Override
    public void onConsumed() {
        // Water is not destroyed when consumed
    }

    @Override
    public String toString() {
        return "Water " + getPosition();
    }

    @Override
    public boolean equals(Object o) { return super.equals(o); }

    @Override
    public int hashCode() { return super.hashCode(); }
}
