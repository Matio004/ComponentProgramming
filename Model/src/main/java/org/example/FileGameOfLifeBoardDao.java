package org.example;

import org.example.exceptions.DaoException;

import java.io.*;

public class FileGameOfLifeBoardDao implements Dao<GameOfLifeBoard> {
    private final String path;

    public FileGameOfLifeBoardDao(String path) {
        this.path = path;
    }

    @Override
    public GameOfLifeBoard read() throws DaoException {
        try (
                FileInputStream inputStream = new FileInputStream(path);
                ObjectInputStream input = new ObjectInputStream(inputStream)
        ) {
            return (GameOfLifeBoard) input.readObject();
        } catch (IOException e) {
            throw new DaoException(DaoException.READ_ERROR, e);
        } catch (ClassNotFoundException e) {
            throw new DaoException(DaoException.NO_CLASS_ERROR, e);
        }
    }

    @Override
    public void write(GameOfLifeBoard obj) throws DaoException {
        try (
                FileOutputStream outputStream = new FileOutputStream(path);
                ObjectOutputStream output = new ObjectOutputStream(outputStream)
        ) {
            output.writeObject(obj);
        } catch (IOException e) {
            throw new DaoException(DaoException.WRITE_ERROR, e);
        }
    }

    @Override
    public void close() throws DaoException {
    }
}
