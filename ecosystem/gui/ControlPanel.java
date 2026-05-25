package ecosystem.gui;

import ecosystem.core.Position;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * this panel have buttons to control the simulation
 * tick, start, stop, reset and add entity
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 */
public class ControlPanel extends JPanel {
    private SimulationController controller;
    private JButton tickBtn;
    private JButton startBtn;
    private JButton stopBtn;
    private JButton resetBtn;
    private JButton addBtn;
    private JFrame parentFrame;

    /**
     * constructor - build the panel with all buttons
     * @param controller the simulation controller
     */
    public ControlPanel(SimulationController controller, JFrame parentFrame) {
        this.controller = controller;
        this.parentFrame = parentFrame;

        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        tickBtn = new JButton("Tick");
        startBtn = new JButton("Start");
        stopBtn = new JButton("Stop");
        resetBtn = new JButton("Reset");
        addBtn = new JButton("Add Entity");

        add(tickBtn);
        add(startBtn);
        add(stopBtn);
        add(resetBtn);
        add(addBtn);

        setupListeners();
    }

    /**
     * this setup what each button do when clicked
     */
    private void setupListeners() {
        tickBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.tick();
            }
        });

        startBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.start();
                startBtn.setEnabled(false);
                stopBtn.setEnabled(true);
            }
        });

        stopBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.stop();
                startBtn.setEnabled(true);
                stopBtn.setEnabled(false);
            }
        });

        resetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.reset();
                startBtn.setEnabled(true);
                stopBtn.setEnabled(false);
            }
        });

        addBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddEntityDialog();
            }
        });

        stopBtn.setEnabled(false);
    }

    /**
     * this open dialog so user can add new entity to map
     */
    private void showAddEntityDialog() {
        String[] types = {"Lion", "Deer", "Rabbit", "OakTree", "Flower", "Rock", "Water"};
        JDialog dialog = new JDialog(parentFrame, "Add Entity", true);
        dialog.setLayout(new GridLayout(4, 2, 5, 5));
        dialog.setSize(300, 180);
        dialog.setLocationRelativeTo(this);

        JLabel typeLabel = new JLabel("Entity Type:");
        JComboBox<String> typeBox = new JComboBox<>(types);
        JLabel rowLabel = new JLabel("Row:");
        JTextField rowField = new JTextField("0");
        JLabel colLabel = new JLabel("Col:");
        JTextField colField = new JTextField("0");
        JButton okBtn = new JButton("Add");
        JButton cancelBtn = new JButton("Cancel");

        dialog.add(typeLabel);
        dialog.add(typeBox);
        dialog.add(rowLabel);
        dialog.add(rowField);
        dialog.add(colLabel);
        dialog.add(colField);
        dialog.add(okBtn);
        dialog.add(cancelBtn);

        okBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int row = Integer.parseInt(rowField.getText().trim());
                    int col = Integer.parseInt(colField.getText().trim());
                    String type = (String) typeBox.getSelectedItem();

                    boolean added = controller.addEntity(type, new Position(row, col));
                    if (!added) {
                        JOptionPane.showMessageDialog(dialog,
                                "cant add entity, position is taken or not valid",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        dialog.dispose();
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog,
                            "please enter valid numbers for row and col",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });

        dialog.setVisible(true);
    }
}