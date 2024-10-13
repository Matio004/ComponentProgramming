import org.example.GameOfLifeBoard;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class GameOfLifeBoardTest {

    @Test
    public void testGameOfLifeBoard() {
        GameOfLifeBoard gameOfLifeBoard = new GameOfLifeBoard(3, 3);
        GameOfLifeBoard gameOfLifeBoard1 = new GameOfLifeBoard(3, 3);

        assertFalse(Arrays.deepEquals(gameOfLifeBoard.getBoard(), gameOfLifeBoard1.getBoard()));
    }

    @Test
    public void testDoStep() {
        // Dead with neighbours
        // Alive with 2 neighbours
        final boolean[][] testBoard = {
                {false, false, false, false},
                {false, true, true, false},
                {false, true, false, false},
                {false, false, false, false}
        };

        final boolean[][] expectedBoard = {
                {false, false, false, false},
                {false, true, true, false},
                {false, true, true, false},
                {false, false, false, false}
        };
        GameOfLifeBoard gameOfLifeBoard = new GameOfLifeBoard(testBoard, 4, 4);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);

        // Alive with 3 neighbours
        gameOfLifeBoard.doStep();
        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard);

        // Alive with 1 neighbour
        final boolean[][] testBoard1 = {
                {false, false, false, false},
                {false, false, false, false},
                {false, true, true, false},
                {false, false, false, false}
        };

        final boolean[][] expectedBoard1 = {
                {false, false, false, false},
                {false, false, false, false},
                {false, false, false, false},
                {false, false, false, false}
        };

        gameOfLifeBoard = new GameOfLifeBoard(testBoard1, 4, 4);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard1);

        // Alive with 0 neighbours
        final boolean[][] testBoard2 = {
                {false, false, false},
                {false, true, false},
                {false, false, false}
        };

        final boolean[][] expectedBoard2 = {
                {false, false, false},
                {false, false, false},
                {false, false, false}
        };

        gameOfLifeBoard = new GameOfLifeBoard(testBoard2, 3, 3);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard2);

        // Alive with 4 neighbours
        final boolean[][] testBoard3 = {
                {false, false, false, false, false},
                {false, false, true, false, false},
                {false, true, true, true, false},
                {false, false, true, false, false},
                {false, false, false, false, false}
        };

        final boolean[][] expectedBoard3 = {
                {false, false, false, false, false},
                {false, true, true, true, false},
                {false, true, false, true, false},
                {false, true, true, true, false},
                {false, false, false, false, false}
        };

        gameOfLifeBoard = new GameOfLifeBoard(testBoard3, 5, 5);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard3);

        // Border case
        final boolean[][] testBoard4 = {
                {false, false, false, false, false},
                {false, false, false, false, false},
                {true, false, false, false, true},
                {true, false, false, false, false},
                {false, false, false, false, false}
        };

        final boolean[][] expectedBoard4 = {
                {false, false, false, false, false},
                {false, false, false, false, false},
                {true, false, false, false, true},
                {true, false, false, false, true},
                {false, false, false, false, false}
        };

        gameOfLifeBoard = new GameOfLifeBoard(testBoard4, 5, 5);
        gameOfLifeBoard.doStep();

        assertArrayEquals(gameOfLifeBoard.getBoard(), expectedBoard4);
    }
}
