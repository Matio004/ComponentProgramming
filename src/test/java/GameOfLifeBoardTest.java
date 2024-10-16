import org.example.GameOfLifeBoard;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class GameOfLifeBoardTest {
    int[] testBoard;
    int[] expectedBoard;

    GameOfLifeBoard gameOfLifeBoard;

    /**
     * Testing the constructor of GameOfLifeBoard
     * Asserting that the initial state of the two generated boards (with the same dimensions) is not the same == boards are randomly generated
     */
    @Test
    public void testGameOfLifeBoard() {
        gameOfLifeBoard = new GameOfLifeBoard(3, 3);
        GameOfLifeBoard gameOfLifeBoard1 = new GameOfLifeBoard(3, 3);

        assertFalse(Arrays.equals(gameOfLifeBoard.getBoard(), gameOfLifeBoard1.getBoard()));
    }

    /**
     * Testing the case of an alive cell with two alive neighbours with the expected result being the remaining of alive in the next step
     * and that a dead cells with three living neighbours comes alive
     */
    @Test
    @DisplayName("Alive with two neighbors remains alive, dead with three neighbours comes alive")
    public void testDoStepDead2Neighbours() {
        testBoard = new int[]{608};

        expectedBoard = new int[]{1632};
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);
    }

    /**
     * Testing the case of an alive cell with three neighbours with the expected result of remaining alive in the next step
     */
    @Test
    @DisplayName("Remaining alive with three neighbours")
    public void testDoStepAlive3Neighbours() {
        testBoard = new int[]{1632};
        expectedBoard = new int[]{1632};
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);
    }

    /**
     * Testing the case of an alive cell dying from underpopulation in the next step due to having only one neighbour
     */
    @Test
    @DisplayName("Dying from underpopulation with only one neighbour")
    public void testDoStepAlive1Neighbour() {
        testBoard = new int[]{1536};

        expectedBoard = new int[]{0};

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);
    }

    /**
     * Testing the case of a single alive cell dying from underpopulation
     */
    @Test
    @DisplayName("Dying from underpopulation with no neighbours")
    public void testDoStepAlive0Neighbours() {
        testBoard = new int[]{16};

        expectedBoard = new int[]{0};

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);
    }

    /**
     * Testing the case of a cell dying from overpopulation while having 4 neighbours
     */
    @Test
    @DisplayName("Dying from overpopulation with 4 neighbours")
    public void testDoStepAlive4Neighbours() {
        testBoard = new int[]{145_536};

        expectedBoard = new int[]{469_440};

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 5, 5);
        gameOfLifeBoard.getBoard();
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);
    }

    /**
     * Testing a case where a cell near the border of a board is checked
     * Ensuring correct borders wrapping
     */
    @Test
    @DisplayName("Border cell checked")
    public void testDoStepBorderCase() {
        // Border case
        testBoard = new int[]{50_176};

        expectedBoard = new int[]{574_464};

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 5, 5);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);
    }

    /**
     * Visual conformation of the game's behaviour done by displaying a binary representation
     */
    @DisplayName("Board with binary representation")
    @Test
    public void testDoStepExtra() {
        // extra test
        testBoard = new int[]{
                0b00_001000_000000_000000_000000_000000,
                0b0000_000000_000000_000000_000000_0110
        };
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 6, 6);
        System.out.println(Arrays.toString(gameOfLifeBoard.getBoard()));
        gameOfLifeBoard.doStep();
        System.out.println(Arrays.toString(gameOfLifeBoard.getBoard()));
        gameOfLifeBoard.doStep();
        System.out.println(Arrays.toString(gameOfLifeBoard.getBoard()));
        gameOfLifeBoard.doStep();
        System.out.println(Arrays.toString(gameOfLifeBoard.getBoard()));
    }

    /**
     * Testing the return of a copy of the board state
     * Ensuring that the returned array does not affect the state
     */
    @Test
    @DisplayName("Returning a copy of a board state")
    public void testGetBoard() {
        testBoard = new int[]{16};
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);
        int[] temp = gameOfLifeBoard.getBoard();
        temp[0] = 120;

        assertFalse(Arrays.equals(gameOfLifeBoard.getBoard(), temp));
        assertArrayEquals(gameOfLifeBoard.getBoard(), testBoard);
    }
}
