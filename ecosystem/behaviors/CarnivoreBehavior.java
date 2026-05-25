package ecosystem.behaviors;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Feeding behavior for carnivores - searches for nearby EdibleByCarnivore entities and eats them.
 */

import ecosystem.entities.animals.Animal;
import ecosystem.entities.AbstractEntity;
import ecosystem.interfaces.EdibleByCarnivore;
import java.util.List;

public class CarnivoreBehavior implements FeedingBehavior {

    /**
     * Finds the closest EdibleByCarnivore entity and eats it.
     * @param eater the animal that is eating
     * @param nearby list of nearby entities
     */
    @Override
    public void eat(Animal eater, List<AbstractEntity> nearby) {
        EdibleByCarnivore closest = null;
        int minDist = Integer.MAX_VALUE;

        for (int i = 0; i < nearby.size(); i++) {
            AbstractEntity entity = nearby.get(i);
            if (entity instanceof EdibleByCarnivore && entity.isAlive()) {
                int dist = eater.getPosition().distanceTo(entity.getPosition());
                if (dist < minDist) {
                    minDist = dist;
                    closest = (EdibleByCarnivore) entity;
                }
            }
        }

        if (closest != null) {
            int energyGained = closest.getNutritionValue();
            int newEnergy = Math.min(eater.getEnergy() + energyGained, eater.getMaxEnergy());
            eater.setEnergy(newEnergy);
            closest.onConsumed();
        }
    }
}
