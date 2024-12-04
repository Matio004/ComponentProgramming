package org.example;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Arrays;
import java.util.List;

public class GameOfLifeCellBox implements Cloneable {
    private final List<GameOfLifeCell> cells;
    private int index = 0;

    /**
     * Wrapped table has fixed length.
     * @param length length of table
     */
    public GameOfLifeCellBox(int length) {
        cells = Arrays.asList(new GameOfLifeCell[length]);
        cells.replaceAll(ignored -> new GameOfLifeCell(false));
    }

    /**
     * Wrapped table contains of cells created in order of cells[].
     * @param cells booleans
     */
    public GameOfLifeCellBox(boolean[] cells) {
        this.cells = Arrays.asList(new GameOfLifeCell[cells.length]);
        for (int i = 0; i < cells.length; i++) {
            this.cells.set(i, new GameOfLifeCell(cells[i]));
        }
    }

    /**
     * Adds item at the end of table.
     * @param cell to append, is not copied
     * @throws IndexOutOfBoundsException when user tries to append full box
     */
    public void append(GameOfLifeCell cell) throws IndexOutOfBoundsException {
        if (index >= cells.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds, box is full!");
        }
        cells.set(index, cell);
        index++;
    }

    /**
     * Calculates count of alive cells.
     * @return count of cells with value = true
     */
    public int countAliveCells() {
        int counter = 0;
        for (GameOfLifeCell cell : cells) {
            if (cell.getCellValue()) {
                counter++;
            }
        }
        return counter;
    }

    /**
     * Calculates count of dead cells.
     * @return count of cells with value = false
     */
    public int countDeadCells() {
        return cells.size() - countAliveCells();
    }

    /**
     * Compares values of all cells.
     * @param o any object
     * @return true - equal; false - not
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        GameOfLifeCellBox that = (GameOfLifeCellBox) o;

        return new EqualsBuilder().append(cells, that.cells).isEquals();
    }

    /**
     * Calculate hash using table of cells.
     * @return hash code
     */
    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(cells).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.NO_FIELD_NAMES_STYLE)
                .append("cells", cells)
                .toString();
    }

    /**
     * Clones an object the same way as the copy constructor does.
     * @return deep copy, clones cells using GameOfLifeCell::clone
     */
    @Override
    public GameOfLifeCellBox clone() {
        GameOfLifeCellBox clone;
        try {
            clone = (GameOfLifeCellBox) super.clone();
        } catch (CloneNotSupportedException e) {
            clone = new GameOfLifeCellBox(cells.size());
        }
        clone.index = index;

        for (int i = 0; i < cells.size(); i++) {
            clone.cells.set(i, cells.get(i).clone());
        }
        return clone;
    }
}
