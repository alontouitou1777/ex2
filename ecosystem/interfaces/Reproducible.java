package ecosystem.interfaces;
/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Interface for entities that can create new instances of themselves.
 */

import ecosystem.core.Environment;

public interface Reproducible {

    boolean reproduce(Environment env);

}
