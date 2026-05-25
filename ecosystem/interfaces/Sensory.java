package ecosystem.interfaces;
/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Interface for entities that can sense or detect other entities in their surroundings.
 */

import ecosystem.core.Environment;
import ecosystem.entities.AbstractEntity;
import java.util.List;

public interface Sensory {

    List<AbstractEntity> sense(Environment env);
}
