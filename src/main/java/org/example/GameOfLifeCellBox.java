package org.example;

public interface GameOfLifeCellBox {
    default int countAliveCells() {
        return -1;
    }

    default int countDeadCells() {
        return -1;
    }
}
