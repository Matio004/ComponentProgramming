package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DensityTest {
    GameOfLifeBoardPrototypeFactory factory = new GameOfLifeBoardPrototypeFactory(
            new GameOfLifeBoard(10, 10, new PlainGameOfLifeSimulator())
    );

    @Test
    void testSetDensity() {
        GameOfLifeBoard board = factory.make();
        Density.LOW.setDensity(board);
        int countAlive = 0;
        for (int i = 0; i < board.getHeight(); i++) {
            countAlive += board.getRow(i).countAliveCells();
        }
        assertEquals(10, countAlive);

        Density.MEDIUM.setDensity(board);
        countAlive = 0;
        for (int i = 0; i < board.getHeight(); i++) {
            countAlive += board.getRow(i).countAliveCells();
        }
        assertEquals(30, countAlive);

        Density.HIGH.setDensity(board);
        countAlive = 0;
        for (int i = 0; i < board.getHeight(); i++) {
            countAlive += board.getRow(i).countAliveCells();
        }
        assertEquals(50, countAlive);
    }
}