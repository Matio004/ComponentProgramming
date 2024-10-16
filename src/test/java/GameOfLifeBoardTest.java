import org.example.GameOfLifeBoard;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class GameOfLifeBoardTest {
    int[] testBoard = new int[]{16};
    int[] expectedBoard;

    GameOfLifeBoard gameOfLifeBoard;
    GameOfLifeBoard gameOfLifeBoard1;

    /**
     * Testing the constructor of GameOfLifeBoard.
     * Asserting that the initial state of the two generated boards
     * (with the same dimensions) is not the same == boards are randomly generated.
     */
    @Test
    public void testGameOfLifeBoard() {
        gameOfLifeBoard = new GameOfLifeBoard(3, 3);
        gameOfLifeBoard1 = new GameOfLifeBoard(3, 3);

        assertNotEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the case of an alive cell with two alive neighbours
     * with the expected result being the remaining of alive in the next step
     * and that a dead cells with three living neighbours comes alive.
     */
    @Test
    @DisplayName("Alive with two neighbors remains alive, dead with three neighbours comes alive")
    public void testDoStepDead2Neighbours() {
        testBoard = new int[]{608};

        expectedBoard = new int[]{1632};
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 4, 4);
        gameOfLifeBoard.doStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the case of an alive cell with three neighbours
     * with the expected result of remaining alive in the next step.
     */
    @Test
    @DisplayName("Remaining alive with three neighbours")
    public void testDoStepAlive3Neighbours() {
        testBoard = new int[]{1632};
        expectedBoard = new int[]{1632};
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 4, 4);
        gameOfLifeBoard.doStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the case of an alive cell dying from underpopulation
     * in the next step due to having only one neighbour.
     */
    @Test
    @DisplayName("Dying from underpopulation with only one neighbour")
    public void testDoStepAlive1Neighbour() {
        testBoard = new int[]{1536};

        expectedBoard = new int[]{0};

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 4, 4);
        gameOfLifeBoard.doStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the case of a single alive cell dying from underpopulation.
     */
    @Test
    @DisplayName("Dying from underpopulation with no neighbours")
    public void testDoStepAlive0Neighbours() {
        testBoard = new int[]{16};

        expectedBoard = new int[]{0};

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 3, 3);
        gameOfLifeBoard.doStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the case of a cell dying from
     * overpopulation while having 4 neighbours.
     */
    @Test
    @DisplayName("Dying from overpopulation with 4 neighbours")
    public void testDoStepAlive4Neighbours() {
        testBoard = new int[]{145_536};

        expectedBoard = new int[]{469_440};

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 5, 5);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 5, 5);
        gameOfLifeBoard.doStep();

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
        testBoard = new int[]{50_176};

        expectedBoard = new int[]{574_464};

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 5, 5);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 5, 5);
        gameOfLifeBoard.doStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing a case where the board is not fitting one integer.
     */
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

        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 6, 6);
        gameOfLifeBoard1 = new GameOfLifeBoard(expectedBoard, 6, 6);

        gameOfLifeBoard.doStep();

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the return of a copy of the board state.
     * Ensuring that the returned array does not affect the state.
     */
    @Test
    @DisplayName("Returning a copy of a board state")
    public void testGet() {
        testBoard = new int[]{16};
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);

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
     * Testing if the same newly created objects are equal.
     */
    @Test
    public void testEqualsSameObjects() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);
        gameOfLifeBoard1 = gameOfLifeBoard;

        assertEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing null board.
     */
    @Test
    @DisplayName("Testing equality - null board")
    public void testEqualsNull() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);
        assertNotEquals(gameOfLifeBoard, null);
    }

    /**
     * Testing equality between new identical objects.
     */
    @Test
    @DisplayName("Testing equality - new object")
    public void testEqualsOtherClass() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);
        assertNotEquals(gameOfLifeBoard, new Object());
    }

    /**
     * Testing the lack of equality between boards of different widths.
     */
    @Test
    @DisplayName("Testing the lack of equality between boards of different widths")
    public void testEqualsDifferentWidth() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);
        gameOfLifeBoard1 = new GameOfLifeBoard(testBoard, 4, 3);
        assertNotEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the lack of equality between boards of different heights.
     */
    @Test
    @DisplayName("Testing the lack of equality between boards of different heights")
    public void testEqualsDifferentHeight() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);
        gameOfLifeBoard1 = new GameOfLifeBoard(testBoard, 3, 4);
        assertNotEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     * Testing the lack of equality between different boards.
     */
    @Test
    @DisplayName("Testing the lack of equality between different boards")
    public void testEqualsDifferentBoard() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);
        gameOfLifeBoard1 = new GameOfLifeBoard(new int[]{17}, 3, 3);
        assertNotEquals(gameOfLifeBoard, gameOfLifeBoard1);
    }

    /**
     *  Testing that hashes for the objects having the same attributes are equal.
     *  Testing that hashes for the objects having different attributes are different.
     */
    @Test
    public void testHashCode() {
        gameOfLifeBoard = new GameOfLifeBoard(testBoard, 3, 3);
        gameOfLifeBoard1 = new GameOfLifeBoard(testBoard, 3, 3);

        assertEquals(gameOfLifeBoard.hashCode(), gameOfLifeBoard1.hashCode());

        gameOfLifeBoard1 = new GameOfLifeBoard(testBoard, 3, 4);
        assertNotEquals(gameOfLifeBoard.hashCode(), gameOfLifeBoard1.hashCode());
    }
}
