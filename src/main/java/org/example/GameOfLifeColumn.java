package org.example;

public class GameOfLifeColumn extends GameOfLifeCellBox {

    /**
     *
     * @param length
     */
    public GameOfLifeColumn(int length) {
        super(length);
    }

    /**
     *
     * @param cells
     */
    public GameOfLifeColumn(boolean[] cells) {
        super(cells);
    }
}
