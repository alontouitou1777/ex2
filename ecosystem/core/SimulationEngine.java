package ecosystem.core;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Manages the simulation - runs ticks, removes dead entities, prints stats.
 * Used as the Model in the MVC architecture for part 2.
 */

import ecosystem.entities.AbstractEntity;
import ecosystem.interfaces.Actable;
import java.util.ArrayList;
import java.util.List;

public class SimulationEngine {

    private Environment environment;
    private int tickCount;

    /**
     * @param environment the simulation environment
     */
    public SimulationEngine(Environment environment) {
        this.environment = environment;
        this.tickCount = 0;
    }

    public Environment getEnvironment() { return environment; }
    public int getTickCount() { return tickCount; }

    /**
     * Performs one simulation tick:
     * 1. All Actable entities act (on a snapshot to avoid concurrent modification)
     * 2. Dead entities are removed
     * 3. Map and stats are printed
     */
    public void tick() {
        tickCount++;
        List<AbstractEntity> snapshot = new ArrayList<>(environment.getAllEntities());

        for (int i = 0; i < snapshot.size(); i++) {
            AbstractEntity e = snapshot.get(i);
            if (e instanceof Actable && e.isAlive()) {
                ((Actable) e).act(environment);
            }
        }

        environment.removeDeadEntities();
        printStats();
    }

    /**
     * Returns count of alive entities of each type for stats panel.
     * @return int array: [total, animals, plants]
     */
    public int[] getStats() {
        List<AbstractEntity> entities = environment.getAllEntities();
        int total = 0, animals = 0, plants = 0;

        for (int i = 0; i < entities.size(); i++) {
            AbstractEntity e = entities.get(i);
            if (e.isAlive()) {
                total++;
                String type = e.getClass().getPackageName();
                if (type.contains("animals")) animals++;
                else if (type.contains("plants")) plants++;
            }
        }
        return new int[]{total, animals, plants};
    }

    /**
     * Prints map and live statistics to console.
     */
    private void printStats() {
        System.out.println("--- Tick " + tickCount + " ---");
        environment.printMap();
        int[] stats = getStats();
        System.out.println("Total Alive: " + stats[0]);
        System.out.println("Animals: " + stats[1]);
        System.out.println("Plants: " + stats[2]);
        System.out.println();
    }
}
