package ecosystem.gui;

import ecosystem.core.Environment;
import ecosystem.entities.AbstractEntity;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

/**
 * this class is show the map of simulation
 * every cell have picture of entity or empty
 * also handel the mouse events
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 */
public class MapPanel extends JPanel {
    private static final int CELL_SIZE = 64;
    private Environment environment;
    private Map<String, ImageIcon> images;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private SelectionListener selectionListener;

    /**
     * interface for when user click on cell
     */
    public interface SelectionListener {
        void onEntitySelected(AbstractEntity entity);
    }

    /**
     * constructor make the panel and load pictures
     * @param environment the environment
     */
    public MapPanel(Environment environment) {
        this.environment = environment;
        images = new HashMap<>();
        loadImages();
        setupMouseListeners();
        int w = environment.getCols() * CELL_SIZE;
        int h = environment.getRows() * CELL_SIZE;
        setPreferredSize(new Dimension(w, h));
    }

    /**
     * this method load all the pictures from folder
     * if picture not found it print message
     */
    private void loadImages() {
        String[] names = {"lion", "deer", "rabbit", "oaktree", "flower", "rock", "water"};
        try {
            for (int i = 0; i < names.length; i++) {
                String name = names[i];
                java.io.File file = new java.io.File("ecosystem/resources/" + name + ".png");

                if (file.exists()) {
                    ImageIcon icon = new ImageIcon(file.getAbsolutePath());
                    Image scaled = icon.getImage().getScaledInstance(CELL_SIZE, CELL_SIZE, Image.SCALE_SMOOTH);
                    images.put(name, new ImageIcon(scaled));
                } else {
                    System.out.println("cant find the image: " + name);
                }
            }
        } catch (Exception ex) {
            System.out.println("problem with loading images!");
        }
    }

    /**
     * this setup mouse listeners
     * one for click and one for hover
     */
    private void setupMouseListeners() {
        addMouseListener(new MouseAdapter() {
            /**
             * when user click on the map
             */
            @Override
            public void mouseClicked(MouseEvent e) {
                int col = e.getX() / CELL_SIZE;
                int row = e.getY() / CELL_SIZE;
                AbstractEntity[][] map = environment.getMap();
                if (row >= 0 && row < map.length && col >= 0 && col < map[0].length) {
                    selectedRow = row;
                    selectedCol = col;
                    AbstractEntity entity = map[row][col];
                    if (selectionListener != null) {
                        selectionListener.onEntitySelected(entity);
                    }
                }
                repaint();
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            /**
             * when user move mouse it show tooltip
             */
            @Override
            public void mouseMoved(MouseEvent e) {
                int col = e.getX() / CELL_SIZE;
                int row = e.getY() / CELL_SIZE;
                AbstractEntity[][] map = environment.getMap();
                if (row >= 0 && row < map.length && col >= 0 && col < map[0].length) {
                    AbstractEntity entity = map[row][col];
                    if (entity != null) {
                        setToolTipText(entity.toString());
                    } else {
                        setToolTipText("this cell is empty (" + row + "," + col + ")");
                    }
                }
            }
        });
    }

    /**
     * set the selection listener
     * @param listener listener to set
     */
    public void setSelectionListener(SelectionListener listener) {
        this.selectionListener = listener;
    }

    /**
     * update the environment and redraw
     * @param environment new environment
     */
    public void updateEnvironment(Environment environment) {
        this.environment = environment;
        repaint();
    }

    /**
     * get image name from the entity
     * @param entity the entity
     * @return string of image name
     */
    private String getImageName(AbstractEntity entity) {
        String name = entity.getClass().getSimpleName();
        return name.toLowerCase();
    }

    /**
     * this draw the all map
     * first draw background then picture then border if selected
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        AbstractEntity[][] map = environment.getMap();

        for (int row = 0; row < environment.getRows(); row++) {
            for (int col = 0; col < environment.getCols(); col++) {
                int x = col * CELL_SIZE;
                int y = row * CELL_SIZE;
                if ((row + col) % 2 == 0) {
                    g.setColor(new Color(144, 238, 144));
                } else {
                    g.setColor(new Color(124, 218, 124));
                }
                g.fillRect(x, y, CELL_SIZE, CELL_SIZE);
                if (map[row][col] != null) {
                    AbstractEntity entity = map[row][col];
                    String imgName = getImageName(entity);
                    ImageIcon icon = images.get(imgName);
                    if (icon != null) {
                        g.drawImage(icon.getImage(), x, y, CELL_SIZE, CELL_SIZE, this);
                    }
                }
                if (row == selectedRow && col == selectedCol) {
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setColor(Color.YELLOW);
                    g2.setStroke(new BasicStroke(3));
                    g2.drawRect(x + 1, y + 1, CELL_SIZE - 2, CELL_SIZE - 2);
                }
            }
        }
    }
}