package org.example;

public class MirrorObserver implements Observer {
    private final String name;
    private GameOfLifeBoard board;

    public MirrorObserver(String name, GameOfLifeBoard board) {
        this.name = name;
        this.board = board;
    }

    /**
     * Updates the state of the observer.
     *
     * @param subject the object being observed
     */
    @Override
    public void update(Subject subject) {
        GameOfLifeBoard concreteSubject = (GameOfLifeBoard) subject;

        for (int i = 0; i < concreteSubject.getHeight(); i++) {
            for (int j = 0; j < concreteSubject.getWidth(); j++) {
                board.set(i, j, concreteSubject.get(i, j).getCellValue());
            }
        }
    }

    @Override
    public String getName() {
        return name;
    };

    public GameOfLifeBoard getBoard() { return board;};
}


