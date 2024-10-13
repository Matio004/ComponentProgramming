import org.example.GameOfLifeBoard;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class GameOfLifeBoardTest {
    int[] testBoard;
    int[] expectedBoard;

    GameOfLifeBoard gameOfLifeBoard;

    @Test
    public void testGameOfLifeBoard() {
        gameOfLifeBoard = new GameOfLifeBoard(3, 3);
        GameOfLifeBoard gameOfLifeBoard1 = new GameOfLifeBoard(3, 3);

        assertFalse(Arrays.equals(gameOfLifeBoard.getBoard(), gameOfLifeBoard1.getBoard()));
    }

    @Test
    public void testDoStepDead2Neighbours() {
        // Dead with neighbours
        // Alive with 2 neighbours
        testBoard = new int[]{608};

        expectedBoard = new int[]{1632};
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);
    }

    @Test
    public void testDoStepAlive3Neighbours() {
        // Alive with 3 neighbours
        testBoard = new int[]{1632};
        expectedBoard = new int[]{1632};
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);
    }

    @Test
    public void testDoStepAlive1Neighbour() {
        // Alive with 1 neighbour
        testBoard = new int[]{1536};

        expectedBoard = new int[]{0};

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);
    }

    @Test
    public void testDoStepAlive0Neighbours() {
        // Alive with 0 neighbours
        testBoard = new int[]{16};

        expectedBoard = new int[]{0};

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);
    }

    @Test
    public void testDoStepAlive4Neighbours() {
        // Alive with 4 neighbours
        testBoard = new int[]{145_536};

        expectedBoard = new int[]{469_440};

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 5, 5);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);
    }
    @Test
    public void testDoStepBorderCase() {
        // Border case
        testBoard = new int[]{50_176};

        expectedBoard = new int[]{574_464};

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 5, 5);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);
    }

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

    @Test
    public void testGetBoard() {
        testBoard = new int[]{16};
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);
        int[] temp = gameOfLifeBoard.getBoard();
        temp[0] = 120;

        assertFalse(Arrays.equals(gameOfLifeBoard.getBoard(), temp));
        assertArrayEquals(gameOfLifeBoard.getBoard(), testBoard);
    }
}
