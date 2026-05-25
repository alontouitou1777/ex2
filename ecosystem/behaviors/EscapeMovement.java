package ecosystem.behaviors;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Movement strategy that escapes from the closest EdibleByCarnivore predator.
 */

import ecosystem.core.Environment;
import ecosystem.core.Position;
import ecosystem.entities.AbstractEntity;
import ecosystem.interfaces.EdibleByCarnivore;
import java.util.List;

public class EscapeMovement implements MovementStrategy {

    /**
     * Moves the entity away from the closest predator (EdibleByCarnivore hunter).
     * @param env the environment
     * @param entity the entity that is moving
     */
    @Override
    public void move(Environment env, AbstractEntity entity) {
        List<AbstractEntity> nearby = env.getNearbyEntities(entity.getPosition());

        AbstractEntity threat = null;
        int minDist = Integer.MAX_VALUE;

        for (int i = 0; i < nearby.size(); i++) {
            AbstractEntity e = nearby.get(i);
            // escape from animals that could eat us (lions etc.)
            if (e instanceof ecosystem.entities.animals.Animal && e.isAlive()) {
                int dist = entity.getPosition().distanceTo(e.getPosition());
                if (dist < minDist) {
                    minDist = dist;
                    threat = e;
                }
            }
        }

        Position current = entity.getPosition();

        if (threat != null) {
            Position threatPos = threat.getPosition();
            int dr = Integer.compare(current.getRow(), threatPos.getRow());
            int dc = Integer.compare(current.getCol(), threatPos.getCol());

            Position next = new Position(current.getRow() + dr, current.getCol() + dc);
            if (env.isPositionFree(next)) {
                env.moveEntityOnMap(current, next, entity);
                return;
            }
        }

        // If no threat or can't escape, move randomly
        java.util.Random rand = new java.util.Random();
        int dr = rand.nextInt(3) - 1;
        int dc = rand.nextInt(3) - 1;
        if (dr == 0 && dc == 0) return;
        Position next = new Position(current.getRow() + dr, current.getCol() + dc);
        if (env.isPositionFree(next)) {
            env.moveEntityOnMap(current, next, entity);
        }
    }
}
