package org.example;

public class PlainGameOfLifeSimulator implements GameOfLifeSimulator {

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

        for (int i = 0; i < board.getHeight(); i++) {
            for (int j = 0; j < board.getWidth(); j++) {
                board.get(i, j).updateState(temp.get(i, j).nextState());
            }
        }
    }
}
