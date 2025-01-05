package org.example;

public class GameOfLifeBoardDaoFactory {
    private GameOfLifeBoardDaoFactory() {

    }

    public static Dao<GameOfLifeBoard> getFileDao(String path) {
        return new FileGameOfLifeBoardDao(path);
    }
}
