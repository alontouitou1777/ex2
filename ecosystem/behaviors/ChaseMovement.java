package ecosystem.behaviors;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Movement strategy that chases the closest EdibleByCarnivore entity.
 */

import ecosystem.core.Environment;
import ecosystem.core.Position;
import ecosystem.entities.AbstractEntity;
import ecosystem.interfaces.EdibleByCarnivore;
import java.util.List;

public class ChaseMovement implements MovementStrategy {

    /**
     * Moves the entity toward the closest EdibleByCarnivore entity.
     * @param env the environment
     * @param entity the entity that is moving
     */
    @Override
    public void move(Environment env, AbstractEntity entity) {
        List<AbstractEntity> nearby = env.getNearbyEntities(entity.getPosition());

        AbstractEntity target = null;
        int minDist = Integer.MAX_VALUE;

        for (int i = 0; i < nearby.size(); i++) {
            AbstractEntity e = nearby.get(i);
            if (e instanceof EdibleByCarnivore && e.isAlive()) {
                int dist = entity.getPosition().distanceTo(e.getPosition());
                if (dist < minDist) {
                    minDist = dist;
                    target = e;
                }
            }
        }

        if (target != null) {
            Position current = entity.getPosition();
            Position targetPos = target.getPosition();

            int dr = Integer.compare(targetPos.getRow(), current.getRow());
            int dc = Integer.compare(targetPos.getCol(), current.getCol());

            Position next = new Position(current.getRow() + dr, current.getCol() + dc);
            if (env.isPositionFree(next)) {
                env.moveEntityOnMap(current, next, entity);
            }
        }
    }
}
