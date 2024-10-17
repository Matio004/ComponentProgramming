package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class GameOfLifeBoardTest {
    int[] testBoard = new int[]{16};

    GameOfLifeBoard gameOfLifeBoard;
    GameOfLifeBoard gameOfLifeBoard1;

    GameOfLifeSimulator simulator = new PlainGameOfLifeSimulator();

    /**
     * Testing the constructor of GameOfLifeBoard.
     * Asserting that the initial state of the two generated boards
     * (with the same dimensions) is not the same == boards are randomly generated.
     */
    @Test
    public void testGameOfLifeBoard() {
        gameOfLifeBoard = new GameOfLifeBoard(3, 3, simulator);
        gameOfLifeBoard1 = new GameOfLifeBoard(3, 3, simulator);

        assertNotEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the return of a copy of the board state.
     * Ensuring that the returned array does not affect the state.
     */
    @Test
    @DisplayName("Returning a copy of a board state")
    public void testGet() {
        testBoard = new int[]{16};
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3, simulator);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == 1 && j == 1) {
                    continue;
                }
                assertFalse(gameOfLifeBoard.get(i, j));
            }
        }
        assertTrue(gameOfLifeBoard.get(1, 1));
    }

    /**
     * Ensuring the correctness of exceptions:
     * - column index cannot be lower than 0
     * - column index cannot be higher than the width
     * - row index cannot be lower than 0
     * - row index cannot be higher than the height
     */
    @Test
    public void testGetExceptions() {
        testBoard = new int[]{16};
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3, simulator);

        assertThrows(IndexOutOfBoundsException.class, ()->gameOfLifeBoard.get(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, ()->gameOfLifeBoard.get(0, -1));
        assertThrows(IndexOutOfBoundsException.class, ()->gameOfLifeBoard.get(3, 0));
        assertThrows(IndexOutOfBoundsException.class, ()->gameOfLifeBoard.get(0, 3));
    }

    /**
     * Testing the set method
     * Ensuring that the cell can be correctly set to dead (false) and alive (true)
     * Ensuring proper boundary checking
     */
    @Test
    public void testSet() {
        testBoard = new int[]{16};
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3, simulator);

        gameOfLifeBoard.set(1, 1, false);
        assertEquals(gameOfLifeBoard, new GameOfLifeBoard(new int[]{0}, 3, 3, simulator));

        gameOfLifeBoard.set(1, 1, true);
        assertEquals(gameOfLifeBoard, new GameOfLifeBoard(new int[]{16}, 3, 3, simulator));

        assertThrows(IndexOutOfBoundsException.class, ()->gameOfLifeBoard.set(15, 0, true));
    }

    /**
     * Testing the getHeight method
     */
    @Test
    public void testGetHeight() {
        gameOfLifeBoard = new GameOfLifeBoard(new int[]{16}, 3, 3, simulator);

        assertEquals(3, gameOfLifeBoard.getHeight());

    }

    /**
     * Testing the getWidth method
     */
    @Test
    public void testGetWidth() {
        gameOfLifeBoard = new GameOfLifeBoard(new int[]{16}, 3, 3, simulator);

        assertEquals(3, gameOfLifeBoard.getWidth());
    }

    /**
     * Testing if the same newly created objects are equal.
     */
    @Test
    public void testEqualsSameObjects() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3, simulator);
        gameOfLifeBoard1 = gameOfLifeBoard;

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing null board.
     */
    @Test
    @DisplayName("Testing equality - null board")
    public void testEqualsNull() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3, simulator);
        assertNotEquals(gameOfLifeBoard, null);
    }

    /**
     * Testing equality between new identical objects.
     */
    @Test
    @DisplayName("Testing equality - new object")
    public void testEqualsOtherClass() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3, simulator);
        assertNotEquals(gameOfLifeBoard, new Object());
    }

    /**
     * Testing the lack of equality between boards of different widths.
     */
    @Test
    @DisplayName("Testing the lack of equality between boards of different widths")
    public void testEqualsDifferentWidth() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3, simulator);
        gameOfLifeBoard1 = new GameOfLifeBoard(testBoard, 4, 3, simulator);
        assertNotEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the lack of equality between boards of different heights.
     */
    @Test
    @DisplayName("Testing the lack of equality between boards of different heights")
    public void testEqualsDifferentHeight() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3, simulator);
        gameOfLifeBoard1 = new GameOfLifeBoard(testBoard, 3, 4, simulator);
        assertNotEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the lack of equality between different boards.
     */
    @Test
    @DisplayName("Testing the lack of equality between different boards")
    public void testEqualsDifferentBoard() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3, simulator);
        gameOfLifeBoard1 = new GameOfLifeBoard(new int[]{17}, 3, 3, simulator);
        assertNotEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     *  Testing that hashes for the objects having the same attributes are equal.
     *  Testing that hashes for the objects having different attributes are different.
     */
    @Test
    public void testHashCode() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3, simulator);
        gameOfLifeBoard1 = new GameOfLifeBoard(testBoard, 3, 3, simulator);

        assertEquals(gameOfLifeBoard.hashCode(), gameOfLifeBoard1.hashCode());

        gameOfLifeBoard1 = new GameOfLifeBoard(testBoard, 3, 4, simulator);
        assertNotEquals(gameOfLifeBoard.hashCode(), gameOfLifeBoard1.hashCode());
    }

    @Test
    public void testToString() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3, simulator);

        assertTrue(gameOfLifeBoard.toString().contains("width"));
        assertTrue(gameOfLifeBoard.toString().contains("height"));
        assertTrue(gameOfLifeBoard.toString().contains("board"));
        assertTrue(gameOfLifeBoard.toString().contains("simulator"));
        assertTrue(gameOfLifeBoard.toString().contains("["));
        assertTrue(gameOfLifeBoard.toString().contains("]"));

    }
}
