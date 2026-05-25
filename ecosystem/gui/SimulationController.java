package ecosystem.gui;

import ecosystem.core.Environment;
import ecosystem.core.SimulationEngine;
import ecosystem.core.Position;
import ecosystem.entities.AbstractEntity;
import ecosystem.entities.animals.Lion;
import ecosystem.entities.animals.Deer;
import ecosystem.entities.animals.Rabbit;
import ecosystem.entities.plants.OakTree;
import ecosystem.entities.plants.Flower;
import ecosystem.entities.resources.Rock;
import ecosystem.entities.resources.Water;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is the controller of the simulation
 * it connect between the user and the model
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 */
public class SimulationController {
    private SimulationEngine engine;
    private Environment environment;
    private Timer autoTimer;
    private List<SimulationObserver> observers;

    /**
     * this interface is for the view so it can get update
     */
    public interface SimulationObserver {
        void onSimulationUpdated();
    }

    /**
     * this is the constructor it make the simulation
     * @param rows the rows number in map
     * @param cols the cols number in map
     */
    public SimulationController(int rows, int cols) {
        environment = new Environment(rows, cols);
        engine = new SimulationEngine(environment);
        observers = new ArrayList<>();
        initEntities();
        autoTimer = new Timer(500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tick();
            }
        });
    }

    /**
     * this method put entities in the map at start
     * it add 3 from each type
     */
    private void initEntities() {
        for (int i = 0; i < 3; i++) {
            Position p = environment.getRandomEmptyPosition();
            environment.addEntity(new Lion(p));
            p = environment.getRandomEmptyPosition();
            environment.addEntity(new Deer(p));
            p = environment.getRandomEmptyPosition();
            environment.addEntity(new Rabbit(p));
            p = environment.getRandomEmptyPosition();
            environment.addEntity(new OakTree(p));
            p = environment.getRandomEmptyPosition();
            environment.addEntity(new Flower(p));
            p = environment.getRandomEmptyPosition();
            environment.addEntity(new Rock(p));
            p = environment.getRandomEmptyPosition();
            environment.addEntity(new Water(p));
        }
    }

    /**
     * this add observer to the list
     * @param obs the observer we want add
     */
    public void addObserver(SimulationObserver obs) {
        observers.add(obs);
    }

    /**
     * this tell all observers that something change
     */
    private void notifyObservers() {
        for (int i = 0; i < observers.size(); i++) {
            observers.get(i).onSimulationUpdated();
        }
    }

    /**
     * do one tick
     */
    public void tick() {
        engine.tick();
        notifyObservers();
    }

    /**
     * this start the simulation automatic
     */
    public void start() {
        autoTimer.start();
    }

    /**
     * this stop the simulation
     */
    public void stop() {
        autoTimer.stop();
    }

    /**
     * this reset all the simulation from begin
     */
    public void reset() {
        autoTimer.stop();
        int r = environment.getRows();
        int c = environment.getCols();
        environment = new Environment(r, c);
        engine = new SimulationEngine(environment);
        initEntities();
        notifyObservers();
    }

    /**
     * this method add new entity to map
     * @param type what type of entity
     * @param pos where to put it
     * @return true if success false if not
     */
    public boolean addEntity(String type, Position pos) {
        if (pos == null) {
            return false;
        }
        if (!environment.isPositionFree(pos)) {
            return false;
        }
        AbstractEntity entity = null;
        if (type.equals("Lion")) {
            entity = new Lion(pos);
        }
        else if (type.equals("Deer")) {
            entity = new Deer(pos);
        }
        else if (type.equals("Rabbit")) {
            entity = new Rabbit(pos);
        }
        else if (type.equals("OakTree")) {
            entity = new OakTree(pos);
        }
        else if (type.equals("Flower")) {
            entity = new Flower(pos);
        }
        else if (type.equals("Rock")) {
            entity = new Rock(pos);
        }
        else if (type.equals("Water")) {
            entity = new Water(pos);
        }
        if (entity == null) {
            return false;
        }
        environment.addEntity(entity);
        notifyObservers();
        return true;
    }

    /**
     * return the environment
     * @return environment
     */
    public Environment getEnvironment() {
        return environment;
    }

    /**
     * return the engine
     * @return engine
     */
    public SimulationEngine getEngine() {
        return engine;
    }
}