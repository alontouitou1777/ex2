package ecosystem.interfaces;
/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Interface for entities that can perform actions in each simulation tick
 */
import ecosystem.core.Environment;

public interface Actable {

    void act(Environment environment);

}
