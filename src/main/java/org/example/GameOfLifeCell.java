package org.example;

public class GameOfLifeCell {
    private boolean value;
    private GameOfLifeCell[] neighbours;

    public GameOfLifeCell(boolean value) {
        this.value = value;
        this.neighbours = new GameOfLifeCell[8];
    }

    public void setNeighbours(GameOfLifeCell[] neighbours) {
        this.neighbours = neighbours;
    }

    public GameOfLifeCell[] getNeighbours() {
        return neighbours;
    }

    public boolean getCellValue() {
        return value;
    }

    public boolean nextState() {
        int aliveNeighbors = 0;
        for (GameOfLifeCell neighbour : neighbours) {
            if (neighbour != null && neighbour.getCellValue()) {
                aliveNeighbors++;
            }
        }

        if (value && (aliveNeighbors < 2 || aliveNeighbors > 3)) {
            return false;
        } else if (!value && aliveNeighbors == 3) {
            return true;
        }
        return value;
    }

    public void updateState(boolean newState) {
        this.value = newState;
    }
}
