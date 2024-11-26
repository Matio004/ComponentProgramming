package org.example;

import java.io.FileNotFoundException;

public class GameOfLifeBoardDaoFactory {
    public Dao<GameOfLifeBoard> getFileDao(String path) throws FileNotFoundException {
        return new FileGameOfLifeBoardDao(path);
    }
}
