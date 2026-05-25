package ecosystem.core;

/**
 * @author Sofia Tenenbaum 320964026
 * @author Alon Twito 209890615
 * @description Represents a 2D position on the map using row and column coordinates.
 */

public class Position {

    private int row;
    private int col;

    /**
     * @param row the row coordinate
     * @param col the column coordinate
     */
    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }

    /**
     * Calculates Manhattan distance to another position.
     * @param other the other position
     * @return Manhattan distance
     */
    public int distanceTo(Position other) {
        if (other == null) return 0;
        return Math.abs(this.row - other.row) + Math.abs(this.col - other.col);
    }

    @Override
    public String toString() {
        return "(" + row + "," + col + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position other = (Position) o;
        return row == other.row && col == other.col;
    }

    @Override
    public int hashCode() {
        return 31 * row + col;
    }
}
