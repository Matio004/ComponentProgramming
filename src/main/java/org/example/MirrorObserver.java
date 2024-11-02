package org.example;

public class MirrorObserver implements Observer {
    private final String name;
    private GameOfLifeBoard board;

    public MirrorObserver(String name, GameOfLifeBoard board) {
        this.name = name;
        this.board = board;
    }

    /**
     * Updates the state of the observer
     *
     * @param y
     * @param x
     * @param cell
     */
    @Override
    public void update(int y, int x, GameOfLifeCell cell) {

    }

    @Override
    public String getName() {
        return name;
    }
}
