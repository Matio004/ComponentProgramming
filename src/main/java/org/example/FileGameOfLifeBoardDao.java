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
    public GameOfLifeBoard read() throws IOException, ClassNotFoundException {
        try (ObjectInputStream input = new ObjectInputStream(inputStream)) {
            return (GameOfLifeBoard) input.readObject();
        }
    }

    @Override
    public void write(GameOfLifeBoard obj) throws IOException {
        try (ObjectOutputStream output = new ObjectOutputStream(outputStream)) {
            output.writeObject(obj);
        }
    }

    @Override
    public void close() throws Exception {
        inputStream.close();
        outputStream.close();
    }
}
