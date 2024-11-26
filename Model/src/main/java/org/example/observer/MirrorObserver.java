package org.example.observer;

import org.example.GameOfLifeBoard;

public class MirrorObserver extends AbstractObserver {
    private final GameOfLifeBoard board;

    public MirrorObserver(String name, GameOfLifeBoard board) throws NullPointerException {
        super(name);
        if (board == null) {
            throw new NullPointerException("Board can not be null!");
        }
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

}
