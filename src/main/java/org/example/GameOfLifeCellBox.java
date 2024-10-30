package org.example;

import java.util.Arrays;
import java.util.Objects;

public class GameOfLifeCellBox {
    private final GameOfLifeCell[] cells;
    private int index = 0;

    public GameOfLifeCellBox(int length) {
        cells = new GameOfLifeCell[length];

        for (int i = 0; i < cells.length; i++) {
            cells[i] = new GameOfLifeCell(false);
        }
    }

    public GameOfLifeCellBox(boolean[] cells) {
        this.cells = new GameOfLifeCell[cells.length];
        for (int i = 0; i < cells.length; i++) {
            this.cells[i] = new GameOfLifeCell(cells[i]);
        }
    }

    public void append(GameOfLifeCell cell) throws IndexOutOfBoundsException {
        cells[index] = cell;
        index++;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        GameOfLifeCellBox that = (GameOfLifeCellBox) o;
        return Objects.deepEquals(cells, that.cells);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(cells);
    }
}
