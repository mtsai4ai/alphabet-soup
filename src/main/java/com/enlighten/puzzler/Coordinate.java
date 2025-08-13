package com.enlighten.puzzler;

/**
 * Represents a coordinate in a 2D grid.
 * This class is used to represent positions on the puzzle board.
 */
public class Coordinate {
    private final int row;
    private final int column;

    /**
     * Constructs a Coordinate with the specified row and column.
     *
     * @param row    the row index of the coordinate
     * @param column the column index of the coordinate
     */
    public Coordinate(int row, int column) {
        this.row = row;
        this.column = column;
    }

    /**
     * Returns the row index of this coordinate.
     *
     * @return the row index
     */
    public int getRow() {
        return row;
    }

    /**
     * Returns the column index of this coordinate.
     *
     * @return the column index
     */
    public int getColumn() {
        return column;
    }

    /**
     * Checks if this coordinate is equal to another object.
     * Two coordinates are considered equal if their row and column indices are the same.
     *
     * @param obj the object to compare with
     * @return true if the object is a Coordinate with the same row and column, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Coordinate)) return false;

        Coordinate other = (Coordinate) obj;
        return row == other.row && column == other.column;
    }

    /**
     * Returns a hash code value for this coordinate.
     * The hash code is computed based on the row and column indices.
     *
     * @return a hash code value for this coordinate
     */
    @Override
    public int hashCode() {
        return 31 * row + column;
    }

    /**
     * Returns a string representation of this coordinate in the format "row:column".
     *
     * @return a string representation of the coordinate
     */
    @Override
    public String toString() {
        return row + ":" + column;
    }
}
