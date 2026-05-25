package ecosystem.gui;

import ecosystem.core.SimulationEngine;
import ecosystem.entities.AbstractEntity;
import ecosystem.entities.LivingEntity;
import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * this panel show informations about entity that selected
 * and also show the statistics of simulation
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 */
public class InfoPanel extends JPanel {

    private JLabel titleLabel;
    private JTextArea entityDetails;
    private JLabel tickLabel;
    private JLabel totalLabel;
    private JLabel animalsLabel;
    private JLabel plantsLabel;
    private JLabel energyLabel;
    private SimulationEngine engine;

    /**
     * constructor - build the panel with all labels
     * @param engine the engine of simulation
     */
    public InfoPanel(SimulationEngine engine) {
        this.engine = engine;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(220, 600));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        titleLabel = new JLabel("Entity Info");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(titleLabel);
        add(Box.createVerticalStrut(10));

        entityDetails = new JTextArea("Click on cell\nto see details.");
        entityDetails.setEditable(false);
        entityDetails.setFont(new Font("Monospaced", Font.PLAIN, 12));
        entityDetails.setLineWrap(true);
        entityDetails.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(entityDetails);
        scroll.setMaximumSize(new Dimension(200, 150));
        scroll.setPreferredSize(new Dimension(200, 150));
        add(scroll);
        add(Box.createVerticalStrut(20));

        JLabel statsTitle = new JLabel("Statistics");
        statsTitle.setFont(new Font("Arial", Font.BOLD, 14));
        statsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(statsTitle);
        add(Box.createVerticalStrut(10));

        tickLabel    = makeLabel("Ticks: 0");
        totalLabel   = makeLabel("Total Alive: 0");
        animalsLabel = makeLabel("Animals: 0");
        plantsLabel  = makeLabel("Plants: 0");
        energyLabel  = makeLabel("Total Energy: 0");

        add(tickLabel);
        add(Box.createVerticalStrut(5));
        add(totalLabel);
        add(Box.createVerticalStrut(5));
        add(animalsLabel);
        add(Box.createVerticalStrut(5));
        add(plantsLabel);
        add(Box.createVerticalStrut(5));
        add(energyLabel);
    }

    /**
     * this method make label with white color
     * @param text the text for label
     * @return the label
     */
    private JLabel makeLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 13));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    /**
     * show the entity details in the text area
     * if entity is null show empty message
     * @param entity the entity to show
     */
    public void showEntity(AbstractEntity entity) {
        if (entity == null) {
            entityDetails.setText("this cell is empty.");
        } else {
            entityDetails.setText(entity.toString());
        }
    }

    /**
     * this update all the statistics labels
     * it get data from engine
     */
    public void updateStats() {
        int[] stats = engine.getStats();
        int ticks = engine.getTickCount();
        int energy = calcTotalEnergy();

        tickLabel.setText("Ticks: " + ticks);
        totalLabel.setText("Total Alive: " + stats[0]);
        animalsLabel.setText("Animals: " + stats[1]);
        plantsLabel.setText("Plants: " + stats[2]);
        energyLabel.setText("Total Energy: " + energy);
    }

    /**
     * this calculate total energy of all entities
     * it go over all entities and sum their energy
     * @return total energy number
     */
    private int calcTotalEnergy() {
        int total = 0;
        List<AbstractEntity> entities = engine.getEnvironment().getAllEntities();
        for (int i = 0; i < entities.size(); i++) {
            AbstractEntity e = entities.get(i);
            if (e instanceof LivingEntity) {
                LivingEntity living = (LivingEntity) e;
                total = total + living.getEnergy();
            }
        }
        return total;
    }
}