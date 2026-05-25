package ecosystem.interfaces;
/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @descriptionefines entities that have a limited amount of resources that can be consumed.
 */

public interface Consumable {

    int getNutritionValue();

    void onConsumed();
}
