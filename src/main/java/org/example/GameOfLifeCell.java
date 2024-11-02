package org.example;

import java.util.ArrayList;
import java.util.Objects;

public class GameOfLifeCell implements Subject{
    private boolean value;
    private GameOfLifeCell[] neighbours = new GameOfLifeCell[8];
    private ArrayList<Observer> observers = new ArrayList<>();

    /**
     * Copies value filed.
     * @param cell object to copy
     */
    public GameOfLifeCell(GameOfLifeCell cell) {
        value = cell.value;
        neighbours = new GameOfLifeCell[8];
    }

    /**
     * Creates cell.
     * @param value true - cell is alive; false - dead
     */
    public GameOfLifeCell(boolean value) {
        this.value = value;
    }

    public boolean getCellValue() {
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
     * @return calculated state
     */
    public boolean nextState() {
        if (value) { // alive
            if (countAliveNeighbours() <= 1) {
                return false;
            }
            return countAliveNeighbours() <= 3;
        }
        // dead with 3 alive
        return countAliveNeighbours() == 3;
    }

    public void updateState(boolean newState) {
        value = newState;
    }

    /**
     * Assigns table of neighbors, not a deap copy.
     * @param neighbours table
     */
    public void setNeighbours(GameOfLifeCell[] neighbours) {
        this.neighbours = neighbours.clone();
    }

    /**
     * Calculates count of alive neighbors.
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
        return value == that.value;
    }

    /**
     * Calculates hash. Uses value only.
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return "GameOfLifeCell{" + "value=" + value + '}';
    }

    /**
     * Attach new observer to the list of observers
     * @param observer
     */
    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    /**
     * Detach observer from the list if the given name is equal to the name of the observer
     * @param name
     */
    @Override
    public void detach(String name) {
        observers.removeIf((object)-> name.equals(object.getName()));
    }

    /**
     * Notify all observers
     */
    @Override
    public void notifyObservers() {
        for (Observer observer: observers) {
            observer.update();
        }
    }
}
