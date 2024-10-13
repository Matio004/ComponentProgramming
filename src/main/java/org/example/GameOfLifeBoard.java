package org.example;


import java.util.Random;

import static java.lang.Math.floorMod;

public class GameOfLifeBoard {
    private boolean[][] board;
    private final int width;
    private final int height;

    /**
     * Creates nested boolean tabel of given size and puts in random values
     *
     * @param width int width of the board
     * @param height int height of the board
     */
    public GameOfLifeBoard(int width, int height) {
        this.width = width;
        this.height = height;
        board = new boolean[height][width];
        Random random = new Random();

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                board[i][j] = random.nextBoolean();
            }
        }
    }

    /**
     * Clones given tabel
     *
     * @param board 2 dimensional tabel
     * @param width int width of the board
     * @param height int height of the board
     */
    public GameOfLifeBoard(boolean[][] board, int width, int height) {
        this.width = width;
        this.height = height;
        this.board = board.clone();
    }

    /**
     *
     * @param x col index
     * @param y row index
     * @return count of neighbours for tile of given coordinates. Max neighbours = 8
     */
    private int countNeighbours(int x, int y) {
        int count = 0;

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                // Java % - is not math accurate
                if (i == 0 && j == 0) {
                    continue;
                }
                if (board[floorMod(y + i, height)][floorMod(x + j, width)]) {
                    count++;
                }
            }
        }

        return count;
    }

    /**
     * Updates temp tabel and replaces current based on following rules:
     *
     */
    public void doStep() {
        boolean[][] temp = new boolean[height][width];

        int neighbours;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                neighbours = countNeighbours(j, i);

                if (board[i][j]) {
                    if (neighbours <= 1) {
                        temp[i][j] = false;
                    } else {
                        temp[i][j] = neighbours <= 3;
                    }
                } else if (neighbours == 3) {
                    temp[i][j] = true;
                }
            }
        }
        board = temp;
    }

    /**
     *
     * @return Returns copy
     */
    public boolean[][] getBoard() {
        return board.clone();
    }
}
