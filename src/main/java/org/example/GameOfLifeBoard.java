package org.example;


import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

import static java.lang.Math.floorMod;

public class GameOfLifeBoard {
    private int[] board;
    private final int width;
    private final int height;

    /**
     * Creates table of int to match size of the board. 1 bit is one cell.
     * Top left corner is the youngest bit.
     *
     * @param width int width of the board
     * @param height int height of the board
     */
    public GameOfLifeBoard(int width, int height) {
        this.width = width;
        this.height = height;

        int countBits = width * height;
        int length = countBits / 32 + 1;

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
     */
    public GameOfLifeBoard(int[] board, int width, int height) {
        this.width = width;
        this.height = height;
        this.board = board.clone();
    }

    /**
     * Distance in line from the youngest bit of board[0].
     * @param y row
     * @param x col
     * @return index of cell counting from tom left
     */
    private int getRawIndex(int y, int x) {
        // Java % is not math accurate
        return floorMod(y, height) * width + floorMod(x, width);
    }

    /**
     * Calculates in which int the cell is located based on coordinates.
     * @param y row
     * @param x col
     * @return index of int in which the cell is stored
     */
    private int getBoardIndex(int y, int x) {
        return getRawIndex(y, x) / (Integer.BYTES * 8);
    }

    /**
     * Calculates which bit represents the cell.
     * @param y row
     * @param x col
     * @return index of required bit
     */
    private int getIndex(int y, int x) {
        return getRawIndex(y, x) - getBoardIndex(y, x) * (Integer.BYTES * 8);
    }

    /**
     * Checks whether the cell is dead or alive.
     * @param y row
     * @param x col
     * @return true - alive; false - dead
     */
    public boolean get(int y, int x) {
        int mask = 1;
        mask <<= getIndex(y, x);

        return (board[getBoardIndex(y, x)] & mask) != 0;
    }

    /**
     * Check whether neighbour cells are alive.
     * @param x col index
     * @param y row index
     * @return count of neighbours for tile of given coordinates. Max neighbours = 8
     */
    private int countNeighbours(int y, int x) {
        int count = 0;

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }
                if (get(y + i, x + j)) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Updates temp tabel and replaces current based on following rules.
     * <ul>
     *     <li>A dead cell with exactly three living neighbors becomes alive in the next step</li>
     *     <li>a living cell with two or three living neighbors remains alive</li>
     *     <li>a living cell with only one neighbor dies from loneliness</li>
     *     <li>a living cell with more than three neighbors dies from crowding</li>
     * </ul>
     *
     */
    public void doStep() {
        int[] temp = new int[board.length];
        int toSet;

        int neighbours;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                neighbours = countNeighbours(i, j);

                if (get(i, j)) {
                    if (neighbours <= 1) {
                        toSet = 0;
                    } else if (neighbours <= 3) {
                        toSet = 1;
                    } else {
                        toSet = 0;
                    }
                } else {
                    if (neighbours == 3) {
                        toSet = 1;
                    } else {
                        toSet = 0;
                    }
                }
                temp[getBoardIndex(i, j)] ^= toSet << getIndex(i, j);
            }
        }
        board = temp;
    }

    /**
     * Auto generated method.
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
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(board), width, height);
    }
}
