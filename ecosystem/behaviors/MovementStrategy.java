package ecosystem.behaviors;
/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 */
import ecosystem.core.Environment;
import ecosystem.entities.AbstractEntity;

public interface MovementStrategy {
    void move(Environment env, AbstractEntity entity);
}