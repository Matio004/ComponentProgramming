package org.example;

import org.example.exceptions.DaoException;

public class FileGameOfLifeBoardDaoDecorator extends GameOfLifeBoardDaoDecorator {
    private final GameOfLifeBoard original;
    private final FileGameOfLifeBoardDao originalDao;

    public FileGameOfLifeBoardDaoDecorator(GameOfLifeBoard original, String path) {
        super(new FileGameOfLifeBoardDao(path));
        this.original = original;
        this.originalDao = new FileGameOfLifeBoardDao(path + ".old");
    }

    @Override
    public void write(GameOfLifeBoard obj) throws DaoException {
        super.write(obj);
        originalDao.write(original);
    }

    @Override
    public GameOfLifeBoard read() throws DaoException {
        return super.read();
    }

    @Override
    public void close() throws DaoException {
        super.close();
        originalDao.close();
    }
}
