package org.example;

public class GameOfLifeBoardDaoFactory {
    public Dao<GameOfLifeBoard> getFileDao(String path) {
        return new FileGameOfLifeBoardDao(path);
    }
}
