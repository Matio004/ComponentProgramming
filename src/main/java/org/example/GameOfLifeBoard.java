package org.example;


import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

public class GameOfLifeBoard {
    private final int[] board;
    private final int width;
    private final int height;

    private final GameOfLifeSimulator simulator;

    public GameOfLifeBoard(GameOfLifeBoard gameOfLifeBoard) {
        this.width = gameOfLifeBoard.width;
        this.height = gameOfLifeBoard.height;

        this.board = gameOfLifeBoard.board.clone();
        this.simulator = gameOfLifeBoard.simulator;
    }

    /**
     * Creates table of int to match size of the board. 1 bit is one cell.
     * Top left corner is the youngest bit.
     *
     * @param width int width of the board
     * @param height int height of the board
     * @param simulator {@link GameOfLifeSimulator} implementation
     */
    public GameOfLifeBoard(int width, int height, GameOfLifeSimulator simulator) {
        this.width = width;
        this.height = height;
        this.simulator = simulator;

        int countBits = width * height;
        int length = countBits / (Integer.BYTES * 8) + 1;

        board = new int[length];
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            board[i] = random.nextInt();
        }
    }

    /**
     * Clones given table.
     *
     * @param board 2 dimensional table
     * @param width int width of the board
     * @param height int height of the board
     * @param simulator {@link GameOfLifeSimulator} implementation
     */
    public GameOfLifeBoard(int[] board, int width, int height, GameOfLifeSimulator simulator) {
        this.width = width;
        this.height = height;
        this.simulator = simulator;
        this.board = board.clone();
    }

    /**
     * Distance in line from the youngest bit of board[0].
     * Ensuring the row and column indices are valid.
     *
     * @param y row
     * @param x col
     * @return index of cell counting from top left
     * @throws IndexOutOfBoundsException if index is lower than 0 or higher than possible
     */
    private int getRawIndex(int y, int x) throws IndexOutOfBoundsException {
        // Java % is not math accurate
        if (y < 0) {
            throw new IndexOutOfBoundsException("Row index " + y + " is lower than 0");
        }
        if (x < 0) {
            throw new IndexOutOfBoundsException("Col index " + x + " is lower than 0");
        }
        if (y >= height) {
            throw new IndexOutOfBoundsException(
                    "Row index " + y + " is out if bounds - height of the board is " + height + '.'
            );
        }
        if (x >= width) {
            throw new IndexOutOfBoundsException(
                    "Col index " + x + " is out if bounds - width of the board is " + width + '.'
            );
        }
        return y * width + x;
    }

    /**
     * Calculates in which int the cell is located based on coordinates.
     *
     * @param y row
     * @param x col
     * @return index of int in which the cell is stored
     */
    private int getBoardIndex(int y, int x) throws IndexOutOfBoundsException {
        return getRawIndex(y, x) / (Integer.BYTES * 8);
    }

    /**
     * Calculates which bit represents the cell.
     *
     * @param y row
     * @param x col
     * @return index of required bit
     */
    private int getIndex(int y, int x) throws IndexOutOfBoundsException {
        return getRawIndex(y, x) - getBoardIndex(y, x) * Integer.BYTES * 8;
    }

    /**
     * Checks whether the cell is dead or alive.
     *
     * @param y row
     * @param x col
     * @return true - alive; false - dead
     */
    public boolean get(int y, int x) throws IndexOutOfBoundsException {
        int mask = 1;
        mask <<= getIndex(y, x);

        return (board[getBoardIndex(y, x)] & mask) != 0;
    }

    /**
     * Inserts value into given position.
     *
     * @param y row
     * @param x col
     * @param value true - alive; false - dead
     */
    public void set(int y, int x, boolean value) throws IndexOutOfBoundsException {
        if (value) {
            board[getBoardIndex(y, x)] |= 1 << getIndex(y, x);
        } else {
            board[getBoardIndex(y, x)] &= ~(1 << getIndex(y, x));
        }
    }

    /**
     * Calls {@link GameOfLifeSimulator}.doStep().
     */
    public void doSimulationStep() {
        simulator.doStep(this);
    }

    /**
     * Auto generated method.
     *
     * @param o any object
     * @return true - equal; false - not
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        GameOfLifeBoard that = (GameOfLifeBoard) o;
        return width == that.width && height == that.height && Objects.deepEquals(board, that.board);
    }

    /**
     * If hashes are equal it means all attributes are the same.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(board), width, height);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GameOfLife{width=");
        stringBuilder.append(width);
        stringBuilder.append(", height=");
        stringBuilder.append(height);
        stringBuilder.append(", board=[\"");

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                stringBuilder.append(get(i, j) ? 1 : 0);
            }
            stringBuilder.append("\"");

            if (i + 1 < height) {
                stringBuilder.append(", \"");
            }
        }
        stringBuilder.append("], simulator=");
        stringBuilder.append(simulator.getClass().getName());
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
