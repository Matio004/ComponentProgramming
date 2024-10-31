package org.example;

public class GameOfLifeRow extends GameOfLifeCellBox {

    /**
     * Creates GameOfLifeRow with fixed length.
     * @param length how many items
     */
    public GameOfLifeRow(int length) {
        super(length);
    }

    /**
     * Creates GameOfLifeRow from boolean values.
     * @param cells booleans
     */
    public GameOfLifeRow(boolean[] cells) {
        super(cells);
    }
}
