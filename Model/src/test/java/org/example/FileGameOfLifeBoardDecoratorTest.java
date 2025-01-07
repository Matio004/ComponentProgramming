package org.example;

import org.example.exceptions.DaoException;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FileGameOfLifeBoardDecoratorTest {

        GameOfLifeBoard board = new GameOfLifeBoard(new boolean[]{
                false, false, false, false, false,
                false, false, false, false, false,
                false, true, true, true, false,
                false, false, false, false, false,
                false, false, false, false, false,
        }, 5, 5, new PlainGameOfLifeSimulator());

        @Test
        void testWriteRead() {
            try(FileGameOfLifeBoardDaoDecorator decorator =
                    new FileGameOfLifeBoardDaoDecorator(board, Paths.get("target", "test").toString())) {
                decorator.write(board);
                assertEquals(board, decorator.read());
            } catch(DaoException e) {
                System.out.println(e.getMessage());
            }
        }

        @Test
        void testWriteIOException(){
            try(FileGameOfLifeBoardDaoDecorator decorator =
                        new FileGameOfLifeBoardDaoDecorator(board, Paths.get("target", "invalid", "invalidFile").toString())) {
                assertThrows(DaoException.class, () -> decorator.write(board));
            } catch(DaoException e) {
                System.out.println(e.getMessage());
            }
        }

        @Test
        void testReadIOException(){
            try(FileGameOfLifeBoardDaoDecorator decorator =
                        new FileGameOfLifeBoardDaoDecorator(board, Paths.get("target", "invalid", "invalidFile").toString())) {
                assertThrows(DaoException.class, decorator::read);
            } catch(DaoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

