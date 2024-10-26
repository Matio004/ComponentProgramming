package org.example;

public class GameOfLifeCellBox {
    private GameOfLifeCell[] cells;

    public GameOfLifeCellBox(int length) {
        cells = new GameOfLifeCell[length];
    }

    public void append(GameOfLifeCell cell) {
        // fixed length
    }

    public int countAliveCells() {
        int counter = 0;
        for (GameOfLifeCell cell : cells) {
            if (cell.getCellValue()) {
                counter++;
            }
        }
        return counter;
    }

    public int countDeadCells() {
        return cells.length - countAliveCells();
    }
}
