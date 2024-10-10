package org.example;


import java.util.Random;

import static java.lang.Math.floorMod;

public class GameBoard {
    private boolean[][] board;
    private final int width;
    private final int height;

    public GameBoard(int width, int height) {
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

    public GameBoard(boolean[][] board, int width, int height) {
        this.width = width;
        this.height = height;
        this.board = board.clone();
    }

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

    public boolean[][] getBoard() {
        return board.clone();
    }
}
