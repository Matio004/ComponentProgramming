package org.example;

import java.io.*;

public class FileGameOfLifeBoardDao implements Dao<GameOfLifeBoard> {
    FileOutputStream outputStream;
    FileInputStream inputStream;

    public FileGameOfLifeBoardDao(String path) throws FileNotFoundException {
        outputStream = new FileOutputStream(path);
        inputStream = new FileInputStream(path);
    }

    @Override
    public GameOfLifeBoard read() throws RuntimeException {
        try (ObjectInputStream input = new ObjectInputStream(inputStream)) {
            return (GameOfLifeBoard) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void write(GameOfLifeBoard obj) throws RuntimeException {
        try (ObjectOutputStream output = new ObjectOutputStream(outputStream)) {
            output.writeObject(obj);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() throws IOException {
        inputStream.close();
        outputStream.close();
    }
}
