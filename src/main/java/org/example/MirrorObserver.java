package org.example;

public class MirrorObserver implements Observer {
    private final String name;
    private GameOfLifeBoard board;

    public MirrorObserver(String name, GameOfLifeBoard board) {
        this.name = name;
        this.board = board;
    }

    @Override
    public void update() {

    }

    @Override
    public String getName() {
        return name;
    }
}
