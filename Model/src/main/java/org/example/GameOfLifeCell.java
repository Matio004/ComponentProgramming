package org.example;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.*;

import static org.apache.commons.lang3.builder.ToStringStyle.SHORT_PREFIX_STYLE;


public class GameOfLifeCell implements Externalizable, Cloneable, Comparable<GameOfLifeCell> {
    private boolean value;
    private GameOfLifeCell[] neighbours = new GameOfLifeCell[8];

    private PropertyChangeSupport support = new PropertyChangeSupport(this);

    /**
     * Copies value filed.
     *
     * @param cell object to copy
     */
    public GameOfLifeCell(GameOfLifeCell cell) {
        value = cell.value;
        neighbours = new GameOfLifeCell[8];
    }

    /**
     * Creates cell.
     *
     * @param value true - cell is alive; false - dead
     */
    public GameOfLifeCell(boolean value) {
        this.value = value;
    }

    public GameOfLifeCell() {
    }

    public boolean getValue() {
        return value;
    }

    /**
     * Calculates next state based on following rules.
     * <ul>
     *     <li>A dead cell with exactly three living neighbors becomes alive in the next step</li>
     *     <li>a living cell with two or three living neighbors remains alive</li>
     *     <li>a living cell with only one neighbor dies from loneliness</li>
     *     <li>a living cell with more than three neighbors dies from crowding</li>
     * </ul>
     *
     * @return calculated state
     */
    public boolean nextState() {
        if (value) {  // alive
            if (countAliveNeighbours() <= 1) {
                return false;
            }
            return countAliveNeighbours() <= 3;
        }
        // dead with 3 alive cells
        return countAliveNeighbours() == 3;
    }

    /**
     * Value setter.
     *
     * @param newState boolean new state
     */
    public void updateState(boolean newState) {
        value = newState;
        support.firePropertyChange("value", !value, value);
    }

    /**
     * Assigns table of neighbors, not a deap copy.
     *
     * @param neighbours table
     * @throws ArrayStoreException cell must have exactly 8 neighbors
     */
    public void setNeighbours(GameOfLifeCell[] neighbours) throws ArrayStoreException {
        if (neighbours.length > 8) {
            throw new ArrayStoreException("Cell must have exactly 8 neighbors!");
        }
        this.neighbours = new GameOfLifeCell[8];

        System.arraycopy(neighbours, 0, this.neighbours, 0, neighbours.length);
        for (int i = neighbours.length; i < 8; i++) {
            this.neighbours[i] = new GameOfLifeCell(false);
        }
    }

    /**
     * Calculates count of alive neighbors.
     *
     * @return count of cells with value = true
     */
    private int countAliveNeighbours() {
        int counter = 0;
        for (GameOfLifeCell neighbour : neighbours) {
            if (neighbour.value) {
                counter++;
            }
        }
        return counter;
    }

    /**
     * Auto generated method. Compares only value
     *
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

        GameOfLifeCell that = (GameOfLifeCell) o;

        return new EqualsBuilder().append(value, that.value).isEquals();
    }


    /**
     * Calculates hash. Uses value only.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(value).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, SHORT_PREFIX_STYLE)
                .append("value", value)
                .toString();
    }

    /**
     * Writes object to stream.
     * @param out the stream to write the object to
     * @throws IOException Any of the usual Input/ Output related exceptions
     */
    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeBoolean(value);
        out.flush();
    }

    /**
     * Reads from stream, binds neighbors.
     * @param in the stream to read data from in order to restore the object
     * @throws IOException If any of the usual Input/ Output related exceptions occur
     * @throws ClassNotFoundException If the class of a serialized object cannot be found
     */
    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        value = in.readBoolean();
        support = new PropertyChangeSupport(this);
    }

    /**
     * Comparison is consistent with equals().
     * @param o the object to be compared.
     * @return 0 if objects are equal, if this > o returns x > 0, if this < o returns x < 0
     */
    @Override
    public int compareTo(GameOfLifeCell o) throws NullPointerException, ClassCastException {
        return (value ? 1 : -1) - (o.value ? 1 : -1);
    }

    /**
     * Clones an object the same way as the copy constructor does.
     * @return new object with empty neighbors
     */
    @Override
    public GameOfLifeCell clone() {
        GameOfLifeCell clone;
        try {
            clone = (GameOfLifeCell) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
        clone.value = value;
        clone.neighbours = new GameOfLifeCell[neighbours.length];

        return clone;
    }

    public void addValueListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void removeValueListener(PropertyChangeListener listener) {
        support.removePropertyChangeListener(listener);
    }

    public void setValue(boolean value) {
        this.value = value;
    }
}
