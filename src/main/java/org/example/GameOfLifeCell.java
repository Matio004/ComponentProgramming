package org.example;

import java.util.Objects;

public class GameOfLifeCell {
    private boolean value;
    private GameOfLifeCell[] neighbours = new GameOfLifeCell[8];

    public GameOfLifeCell(GameOfLifeCell cell) {
        value = cell.value;
        neighbours = new GameOfLifeCell[8];
    }

    public GameOfLifeCell(boolean value) {
        this.value = value;
    }

    public boolean getCellValue() {
        return value;
    }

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

    public void setNeighbours(GameOfLifeCell[] neighbours) {
        this.neighbours = neighbours;
    }

    private int countAliveNeighbours() {
        int counter = 0;
        for (GameOfLifeCell neighbour : neighbours) {
            if (neighbour.value) {
                counter++;
            }
        }
        return counter;
    }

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

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return "GameOfLifeCell{" + "value=" + value + '}';
    }
}
