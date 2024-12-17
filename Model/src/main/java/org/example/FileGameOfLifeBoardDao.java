package org.example;

import java.io.*;

public class FileGameOfLifeBoardDao implements Dao<GameOfLifeBoard> {
    private String path;

    public FileGameOfLifeBoardDao(String path) throws FileNotFoundException {
        this.path = path;
    }

    @Override
    public GameOfLifeBoard read() throws RuntimeException {
        try (
                FileInputStream inputStream = new FileInputStream(path);
                ObjectInputStream input = new ObjectInputStream(inputStream)
        ) {
            return (GameOfLifeBoard) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void write(GameOfLifeBoard obj) throws RuntimeException {
        try (
                FileOutputStream outputStream = new FileOutputStream(path);
                ObjectOutputStream output = new ObjectOutputStream(outputStream)
        ) {
            output.writeObject(obj);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() throws IOException {
    }
}
