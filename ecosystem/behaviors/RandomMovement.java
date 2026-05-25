package ecosystem.behaviors;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 */

import ecosystem.core.Environment;
import ecosystem.core.Position;
import ecosystem.entities.AbstractEntity;
import java.util.Random;

public class RandomMovement implements MovementStrategy {

    private final Random random = new Random();

    @Override
    public void move(Environment env, AbstractEntity entity) {
        int dr = random.nextInt(3) - 1;
        int dc = random.nextInt(3) - 1;

        if (dr == 0 && dc == 0) return;

        Position currentPos = entity.getPosition();
        Position nextPos = new Position(currentPos.getRow() + dr, currentPos.getCol() + dc);

        if (env.isPositionFree(nextPos)) {

            env.moveEntityOnMap(currentPos, nextPos, entity);
        }
    }
}