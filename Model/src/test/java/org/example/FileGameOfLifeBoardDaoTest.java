package org.example;

import org.example.exceptions.DaoException;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.nio.file.Paths;

import static org.example.GameOfLifeBoardDaoFactory.getFileDao;
import static org.junit.jupiter.api.Assertions.*;

class FileGameOfLifeBoardDaoTest {
    GameOfLifeBoard board = new GameOfLifeBoard(new boolean[]{
            false, false, false, false, false,
            false, false, false, false, false,
            false, true, true, true, false,
            false, false, false, false, false,
            false, false, false, false, false,
    }, 5, 5, new PlainGameOfLifeSimulator());

    @Test
    void testWriteRead() {
        try (FileGameOfLifeBoardDao dao = (FileGameOfLifeBoardDao) getFileDao(
                Paths.get("target", "test").toString())
        ) {
            dao.write(board);
            assertEquals(board, dao.read());
        } catch (DaoException e){
            System.out.println(e.getMessage());
        }
    }

    @Test
    void testWriteIOException(){
        try (FileGameOfLifeBoardDao dao = (FileGameOfLifeBoardDao) getFileDao(
                Paths.get("target", "invalid", "invalidFile").toString())
        ) {
            assertThrows(DaoException.class, () -> dao.write(board));
        }
    }

    @Test
    void testReadIOException(){
        try (FileGameOfLifeBoardDao dao = (FileGameOfLifeBoardDao) getFileDao(
                Paths.get("target", "invalid", "invalidFile").toString())
        ) {
            assertThrows(DaoException.class, dao::read);
        }
    }
}