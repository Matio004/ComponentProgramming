package org.example;

public class GameOfLifeColumn extends GameOfLifeCellBox {

    /**
     * Creates GameOfLifeColumn with fixed length.
     * @param length how many items
     */
    public GameOfLifeColumn(int length) {
        super(length);
    }

    /**
     * Creates GameOfLifeColumn from boolean values.
     * @param cells table of boolean
     */
    public GameOfLifeColumn(boolean[] cells) {
        super(cells);
    }
}
