package ecosystem.interfaces;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description interface for entities that can be consumed by carnivores.
 */

public interface EdibleByCarnivore extends Consumable {
    int getNutritionValue();
    void onConsumed();
}