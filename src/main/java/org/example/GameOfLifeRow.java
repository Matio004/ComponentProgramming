package org.example;

public class GameOfLifeRow extends GameOfLifeCellBox {
    public GameOfLifeRow(int length) {
        super(length);
    }

    /**
     * @param cells
     */
    public GameOfLifeRow(boolean[] cells) {
        super(cells);
    }
}
