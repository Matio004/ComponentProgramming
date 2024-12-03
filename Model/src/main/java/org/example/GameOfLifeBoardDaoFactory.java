package org.example;

import java.io.FileNotFoundException;

public class GameOfLifeBoardDaoFactory {
    private GameOfLifeBoardDaoFactory() {

    }

    public static Dao<GameOfLifeBoard> getFileDao(String path) throws FileNotFoundException {
        return new FileGameOfLifeBoardDao(path);
    }
}
