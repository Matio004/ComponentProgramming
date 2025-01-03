package org.example;

import org.example.exceptions.DaoException;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.io.IOException;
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
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void testWriteIOException(){
        String invalidPath ="target/invalid/invalidFile";
        FileGameOfLifeBoardDao dao = new FileGameOfLifeBoardDao(invalidPath);
        dao.write(board);
        DaoException daoException = assertThrows(DaoException.class, ()->{
            dao.write(board);
        });
        assertEquals(DaoException.WRITE_ERROR, daoException.getLocalizedMessage());
    }

    @Test
    void testReadIOException(){
        String invalidPath ="target/invalid/invalidFile";
        FileGameOfLifeBoardDao dao = new FileGameOfLifeBoardDao(invalidPath);
        DaoException daoException = assertThrows(DaoException.class, ()->{
            dao.read();
        });
        assertEquals(DaoException.READ_ERROR, daoException.getLocalizedMessage());
    }
}