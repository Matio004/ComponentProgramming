package org.example;

import static java.lang.Math.floorMod;

public class PlainGameOfLifeSimulator implements GameOfLifeSimulator {

    /**
     * Check whether neighbour cells are alive.
     * @param x col index
     * @param y row index
     * @param board board
     * @return count of neighbours for tile of given coordinates. Max neighbours = 8
     */
    private int countNeighbours(int y, int x, GameOfLifeBoard board) {
        GameOfLifeCell cell = board.getCell(x, y);
        GameOfLifeCell[] neighbour = cell.getNeighbours();

        int count = 0;

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }
                if (board.get(
                        // wraps the board
                        floorMod(y + i, board.getHeight()), floorMod(x + j, board.getWidth())
                )) {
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
     */
    @Override
    public void doStep(GameOfLifeBoard board) {
        GameOfLifeBoard temp = new GameOfLifeBoard(board);

        int neighbours;
        for (int i = 0; i < board.getHeight(); i++) {
            for (int j = 0; j < board.getWidth(); j++) {
                neighbours = countNeighbours(i, j, temp);

                if (temp.get(i, j)) {
                    if (neighbours <= 1) {
                        board.set(i, j, false);
                    } else {
                        board.set(i, j, neighbours <= 3);
                    }
                } else {
                    board.set(i, j, neighbours == 3);
                }
            }
        }
    }
}
