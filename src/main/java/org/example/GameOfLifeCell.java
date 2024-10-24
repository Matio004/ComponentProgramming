package org.example;

public class GameOfLifeCell {
    private boolean value;
    private GameOfLifeCell neighbours;

    public GameOfLifeCell(boolean value, GameOfLifeCell neighbours) {
        this.value = value;
        this.neighbours = neighbours;
    }

    public boolean getCellValue() {
        return false;
    }

    public boolean nextState() {
        return false;
    }

    public void updateState(boolean newState) {

    }


}
