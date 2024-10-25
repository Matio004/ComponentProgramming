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

        for (GameOfLifeCell neighbours : cell.getNeighbours()) {
            if (neighbour != null && neighbours.getCellValue()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Updates temp table and replaces current based on following rules.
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
                GameOfLifeCell cell = temp.getCell(i, j);
                boolean nextState = cell.getCellValue();
                board.getCell(i,j).updateState(nextState);
            }
        }
    }
}
