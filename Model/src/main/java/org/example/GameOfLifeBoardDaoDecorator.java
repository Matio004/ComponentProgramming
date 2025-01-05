package org.example;

import org.example.exceptions.DaoException;

public abstract class GameOfLifeBoardDaoDecorator implements Dao<GameOfLifeBoard> {

    private final Dao<GameOfLifeBoard> delegate;

    public GameOfLifeBoardDaoDecorator(Dao<GameOfLifeBoard> delegate) {
        this.delegate = delegate;
    }

    @Override
    public void write(GameOfLifeBoard obj) throws DaoException {
        delegate.write(obj);
    }

    @Override
    public GameOfLifeBoard read() throws DaoException {
        return delegate.read();
    }

    @Override
    public void close() throws DaoException {
        try {
            delegate.close();
        } catch (Exception e) {
            throw new DaoException("", e);
        }
    }
}
