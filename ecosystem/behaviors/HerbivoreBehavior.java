package ecosystem.behaviors;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Feeding behavior for herbivores - searches for nearby EdibleByHerbivore entities and eats them.
 */

import ecosystem.entities.animals.Animal;
import ecosystem.entities.AbstractEntity;
import ecosystem.interfaces.EdibleByHerbivore;
import ecosystem.interfaces.Consumable;
import java.util.List;

public class HerbivoreBehavior implements FeedingBehavior {

    /**
     * Finds the closest EdibleByHerbivore entity and eats it.
     * @param eater the animal that is eating
     * @param nearby list of nearby entities
     */
    @Override
    public void eat(Animal eater, List<AbstractEntity> nearby) {
        for (int i = 0; i < nearby.size(); i++) {
            AbstractEntity entity = nearby.get(i);
            if (entity instanceof EdibleByHerbivore && entity instanceof Consumable && entity.isAlive()) {
                Consumable target = (Consumable) entity;
                int energyGained = target.getNutritionValue();
                int newEnergy = Math.min(eater.getEnergy() + energyGained, eater.getMaxEnergy());
                eater.setEnergy(newEnergy);
                target.onConsumed();
                break;
            }
        }
    }
}
