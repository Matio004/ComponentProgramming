package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlainGameOfLifeSimulatorTest {
    boolean[] testBoard;
    boolean[] expectedBoard;

    GameOfLifeBoard gameOfLifeBoard;
    GameOfLifeBoard gameOfLifeBoard1;

    GameOfLifeSimulator simulator = new PlainGameOfLifeSimulator();

    /**
     * Testing the case of an alive cell with two alive neighbours
     * with the expected result being the remaining of alive in the next step
     * and that a dead cells with three living neighbours comes alive.
     */
    @Test
    @DisplayName("Alive with two neighbors remains alive, dead with three neighbours comes alive")
    public void testDoStepDead2Neighbours() {
        testBoard = new boolean[]{
                false, false, false, false,
                false, true, true, false,
                false, true, false, false,
                false, false, false, false
        };

        expectedBoard = new boolean[]{
                false, false, false, false,
                false, true, true, false,
                false, true, true, false,
                false, false, false, false
        };
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4, simulator);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 4, 4, simulator);
        gameOfLifeBoard.doSimulationStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the case of an alive cell with three neighbours
     * with the expected result of remaining alive in the next step.
     */
    @Test
    @DisplayName("Remaining alive with three neighbours")
    public void testDoStepAlive3Neighbours() {
        testBoard = new boolean[]{
                false, false, false, false,
                false, true, true, false,
                false, true, true, false,
                false, false, false, false
        };
        expectedBoard = new boolean[]{
                false, false, false, false,
                false, true, true, false,
                false, true, true, false,
                false, false, false, false
        };
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4, simulator);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 4, 4, simulator);
        gameOfLifeBoard.doSimulationStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the case of an alive cell dying from underpopulation
     * in the next step due to having only one neighbour.
     */
    @Test
    @DisplayName("Dying from underpopulation with only one neighbour")
    public void testDoStepAlive1Neighbour() {
        testBoard = new boolean[]{
                false, false, false, false,
                false, false, false, false,
                false, true, true, false,
                false, false, false, false
        };

        expectedBoard = new boolean[]{
                false, false, false, false,
                false, false, false, false,
                false, false, false, false,
                false, false, false, false
        };

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4, simulator);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 4, 4, simulator);
        gameOfLifeBoard.doSimulationStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the case of a single alive cell dying from underpopulation.
     */
    @Test
    @DisplayName("Dying from underpopulation with no neighbours")
    public void testDoStepAlive0Neighbours() {
        testBoard = new boolean[]{
                false, false, false,
                false, true, false,
                false, false, false
        };
        expectedBoard = new boolean[]{
                false, false, false,
                false, false, false,
                false, false, false
        };

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3, simulator);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 3, 3, simulator);
        gameOfLifeBoard.doSimulationStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the case of a cell dying from
     * overpopulation while having 4 neighbours.
     */
    @Test
    @DisplayName("Dying from overpopulation with 4 neighbours")
    public void testDoStepAlive4Neighbours() {
        testBoard = new boolean[]{
                false, false, false, false, false,
                false, false, true, false, false,
                false, true, true, true, false,
                false, false, true, false, false,
                false, false, false, false, false
        };

        expectedBoard = new boolean[]{
                false, false, false, false, false,
                false, true, true, true, false,
                false, true, false, true, false,
                false, true, true, true, false,
                false, false, false, false, false
        };

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 5, 5, simulator);

        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 5, 5, simulator);

        gameOfLifeBoard.doSimulationStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing a case where a cell near the border of a board is checked.
     * Ensuring correct borders wrapping.
     */
    @Test
    @DisplayName("Border cell checked")
    public void testDoStepBorderCase() {
        // Border case
        testBoard = new boolean[]{
                false, false, false, false, false,
                false, false, false, false, false,
                true, false, false, false, true,
                true, false, false, false, false,
                false, false, false, false, false
        };

        expectedBoard = new boolean[]{
                false, false, false, false, false,
                false, false, false, false, false,
                true, false, false, false, true,
                true, false, false, false, true,
                false, false, false, false, false
        };

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 5, 5, simulator);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 5, 5, simulator);
        gameOfLifeBoard.doSimulationStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }
/*
    *//**
     * Testing a case where the board is not fitting one integer.
     *//*
    @Test
    @DisplayName("Board not fitting one integer")
    public void testDoStepManyPieces() {
        // Multiple board pieces
        testBoard = new int[]{
                0b00_001000_000000_000000_000000_000000,
                0b0000_000000_000000_000000_000000_0110
        };
        expectedBoard = new int[]{
                0b00_011000_000000_000000_000000_000000,
                0b0000_000000_000000_000000_000000_0110
        };

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 6, 6, simulator);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 6, 6, simulator);

        gameOfLifeBoard.doSimulationStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }*/
}