package org.example;

public class GameOfLifeBoardPrototypeFactory implements PrototypeFactory<GameOfLifeBoard> {
    private final GameOfLifeBoard board;

    public GameOfLifeBoardPrototypeFactory(GameOfLifeBoard board) {
        this.board = board;
    }

    /**
     * Clones prototype passed through constructor.
     * @return a clone
     */
    @Override
    public GameOfLifeBoard make() {
        return board.clone();
    }
}
