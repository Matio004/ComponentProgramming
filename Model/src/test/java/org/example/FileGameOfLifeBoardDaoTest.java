package org.example;

import org.junit.jupiter.api.Test;

import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

class FileGameOfLifeBoardDaoTest {
    GameOfLifeBoardDaoFactory factory = new GameOfLifeBoardDaoFactory();
    GameOfLifeBoard board = new GameOfLifeBoard(new boolean[] {
            false, false, false, false, false,
            false, false, false, false, false,
            false, true, true, true, false,
            false, false, false, false, false,
            false, false, false, false, false,
    }, 5, 5, new PlainGameOfLifeSimulator());

    @Test
    void testWriteRead() {
        try (FileGameOfLifeBoardDao dao = (FileGameOfLifeBoardDao) factory.getFileDao(
                Paths.get("target","test").toString())
        ) {
            dao.write(board);
            assertEquals(board, dao.read());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}