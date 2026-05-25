package ecosystem.interfaces;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Interface for entities that have the ability to eat other entities to gain energy.
 */
public interface Eater {

    boolean eat(Consumable target);

}
