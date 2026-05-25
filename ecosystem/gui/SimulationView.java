package ecosystem.gui;

import javax.swing.*;
import java.awt.*;

/**
 * The main window - puts all the panels together.
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 */
public class SimulationView extends JFrame implements SimulationController.SimulationObserver {

    private SimulationController controller;
    private MapPanel mapPanel;
    private InfoPanel infoPanel;
    private ControlPanel controlPanel;

    /**
     * Builds the main window with all panels.
     * @param controller the controller
     */
    public SimulationView(SimulationController controller) {
        this.controller = controller;
        controller.addObserver(this);

        setTitle("Ecosystem Simulation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        mapPanel = new MapPanel(controller.getEnvironment());
        JScrollPane mapScroll = new JScrollPane(mapPanel);
        add(mapScroll, BorderLayout.CENTER);

        infoPanel = new InfoPanel(controller.getEngine());
        add(infoPanel, BorderLayout.EAST);

        controlPanel = new ControlPanel(controller, this);
        add(controlPanel, BorderLayout.SOUTH);

        mapPanel.setSelectionListener(new MapPanel.SelectionListener() {
            @Override
            public void onEntitySelected(ecosystem.entities.AbstractEntity entity) {
                infoPanel.showEntity(entity);
            }
        });

        infoPanel.updateStats();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Called after every tick to refresh the screen.
     */
    @Override
    public void onSimulationUpdated() {
        mapPanel.updateEnvironment(controller.getEnvironment());
        infoPanel.updateStats();
        mapPanel.repaint();
    }
}