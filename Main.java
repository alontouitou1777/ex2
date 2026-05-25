import ecosystem.gui.SimulationController;
import ecosystem.gui.SimulationView;
import javax.swing.SwingUtilities;

/**
 * main class - start the simulation
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 */
public class Main {

    /**
     * this start the program and open the window
     * @param args not used
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SimulationController controller = new SimulationController(10, 10);
            new SimulationView(controller);
        });
    }
}