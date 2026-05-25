package ecosystem.behaviors;
/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 */

import ecosystem.entities.animals.Animal;
import ecosystem.entities.AbstractEntity;
import java.util.List;

public interface FeedingBehavior {
    void eat(Animal eater, List<AbstractEntity> nearby);
}