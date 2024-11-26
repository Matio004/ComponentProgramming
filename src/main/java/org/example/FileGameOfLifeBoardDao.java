package org.example;

import java.io.File;
import java.nio.file.Paths;

public class FileGameOfLifeBoardDao implements Dao<GameOfLifeBoard> {


    public FileGameOfLifeBoardDao(String path) {

    }

    /**
     * @return
     */
    @Override
    public GameOfLifeBoard read() {
        return null;
    }

    /**
     * @param obj
     */
    @Override
    public void write(GameOfLifeBoard obj) {

    }

    /**
     * @throws Exception
     */
    @Override
    public void close() throws Exception {

    }
}
