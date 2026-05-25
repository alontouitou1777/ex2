package ecosystem.core;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Manages the simulation world - the map, all entities, and spatial queries.
 */

import ecosystem.entities.AbstractEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Environment {

    private int rows;
    private int cols;
    private AbstractEntity[][] map;
    private List<AbstractEntity> entities;

    /**
     * @param rows number of rows in the map
     * @param cols number of columns in the map
     */
    public Environment(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.map = new AbstractEntity[rows][cols];
        this.entities = new ArrayList<>();
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public List<AbstractEntity> getAllEntities() { return entities; }

    /**
     * Returns the full map - used by GUI to render entities.
     * @return 2D array of entities
     */
    public AbstractEntity[][] getMap() { return map; }

    /**
     * Checks if a position is within bounds and empty.
     * @param pos the position to check
     * @return true if free
     */
    public boolean isPositionFree(Position pos) {
        if (pos.getRow() < 0 || pos.getRow() >= rows || pos.getCol() < 0 || pos.getCol() >= cols)
            return false;
        return map[pos.getRow()][pos.getCol()] == null;
    }

    /**
     * Returns all entities within Manhattan distance 2 from pos (excluding pos itself).
     * @param pos center position
     * @return list of nearby entities
     */
    public List<AbstractEntity> getNearbyEntities(Position pos) {
        List<AbstractEntity> nearby = new ArrayList<>();
        for (int i = 0; i < entities.size(); i++) {
            AbstractEntity a = entities.get(i);
            if (pos.distanceTo(a.getPosition()) <= 2 && !a.getPosition().equals(pos)) {
                nearby.add(a);
            }
        }
        return nearby;
    }

    /**
     * Adds an entity to the map at its position.
     * @param entity entity to add
     * @return true if added successfully
     */
    public boolean addEntity(AbstractEntity entity) {
        if (entity == null) return false;
        Position p = entity.getPosition();
        if (isPositionFree(p)) {
            map[p.getRow()][p.getCol()] = entity;
            return entities.add(entity);
        }
        return false;
    }

    /**
     * Removes an entity from the map.
     * @param entity entity to remove
     * @return true if removed successfully
     */
    public boolean removeEntity(AbstractEntity entity) {
        if (entity == null) return false;
        Position p = entity.getPosition();
        map[p.getRow()][p.getCol()] = null;
        return entities.remove(entity);
    }

    /**
     * Removes all dead entities from the map and entity list.
     */
    public void removeDeadEntities() {
        for (int i = entities.size() - 1; i >= 0; i--) {
            AbstractEntity e = entities.get(i);
            if (!e.isAlive()) {
                map[e.getPosition().getRow()][e.getPosition().getCol()] = null;
                entities.remove(i);
            }
        }
    }

    /**
     * Moves an entity from oldPos to newPos on the map.
     * @param oldPos current position
     * @param newPos target position
     * @param entity the entity to move
     */
    public void moveEntityOnMap(Position oldPos, Position newPos, AbstractEntity entity) {
        map[oldPos.getRow()][oldPos.getCol()] = null;
        map[newPos.getRow()][newPos.getCol()] = entity;
        entity.setPosition(newPos);
    }

    /**
     * Finds an empty adjacent position (Manhattan distance 1) near the given position.
     * @param pos center position
     * @return empty position or null if none found
     */
    public Position findEmptyPositionNear(Position pos) {
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) continue;
                Position neighbor = new Position(pos.getRow() + i, pos.getCol() + j);
                if (isPositionFree(neighbor)) return neighbor;
            }
        }
        return null;
    }

    /**
     * Returns a random empty position on the map.
     * @return empty position or null if none found after 100 attempts
     */
    public Position getRandomEmptyPosition() {
        Random rand = new Random();
        for (int i = 0; i < 100; i++) {
            Position p = new Position(rand.nextInt(rows), rand.nextInt(cols));
            if (isPositionFree(p)) return p;
        }
        return null;
    }

    /**
     * Prints the map to console using entity symbols.
     */
    public void printMap() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (map[i][j] == null) System.out.print(".  ");
                else System.out.print(map[i][j].getSymbol() + "  ");
            }
            System.out.println();
        }
    }
}
