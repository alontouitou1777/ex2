package ecosystem.interfaces;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Defines the ability of an entity to move between positions on the map.
 */
import ecosystem.core.Environment;

public interface Movable {
    boolean move(Environment env);
}
