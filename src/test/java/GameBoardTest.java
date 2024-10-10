import org.example.GameBoard;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class GameBoardTest {

    @Test
    public void testGameBoard() {
        GameBoard gameBoard = new GameBoard(3, 3);
        GameBoard gameBoard1 = new GameBoard(3, 3);

        assertFalse(Arrays.deepEquals(gameBoard.getBoard(), gameBoard1.getBoard()));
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
        GameBoard gameBoard = new GameBoard(testBoard, 4, 4);
        gameBoard.doStep();

        assertArrayEquals(gameBoard.getBoard(), expectedBoard);

        // Alive with 3 neighbours
        gameBoard.doStep();
        assertArrayEquals(gameBoard.getBoard(), expectedBoard);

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

        gameBoard = new GameBoard(testBoard1, 4, 4);
        gameBoard.doStep();

        assertArrayEquals(gameBoard.getBoard(), expectedBoard1);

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

        gameBoard = new GameBoard(testBoard2, 3, 3);
        gameBoard.doStep();

        assertArrayEquals(gameBoard.getBoard(), expectedBoard2);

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

        gameBoard = new GameBoard(testBoard3, 5, 5);
        gameBoard.doStep();

        assertArrayEquals(gameBoard.getBoard(), expectedBoard3);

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

        gameBoard = new GameBoard(testBoard4, 5, 5);
        gameBoard.doStep();

        assertArrayEquals(gameBoard.getBoard(), expectedBoard4);
    }
}
