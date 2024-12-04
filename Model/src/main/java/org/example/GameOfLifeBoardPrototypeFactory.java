package org.example;

public class GameOfLifeBoardPrototypeFactory implements PrototypeFactory<GameOfLifeBoard> {
    private final GameOfLifeBoard board;

    public GameOfLifeBoardPrototypeFactory(GameOfLifeBoard board) {
        this.board = board;
    }

    /**
     * @return
     */
    @Override
    public GameOfLifeBoard make() {
        return board.clone();
    }
}
