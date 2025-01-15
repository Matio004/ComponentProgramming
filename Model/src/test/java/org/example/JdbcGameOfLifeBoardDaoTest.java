package org.example;

import org.example.exceptions.DaoJdbcException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JdbcGameOfLifeBoardDaoTest {
    @Test
    void testWriteRead() {
        GameOfLifeBoard board = new GameOfLifeBoard(new boolean[] {
                false, false, false, false, false,
                false, false, true, false, false,
                false, false, true, false, false,
                false, false, true, false, false,
                false, false, false, false, false,
        }, 5, 5, new PlainGameOfLifeSimulator());
        try (JdbcGameOfLifeBoardDao dao = new JdbcGameOfLifeBoardDao("ty")) {
            assertThrows(DaoJdbcException.class, dao::read);
            dao.write(board);
            GameOfLifeBoard board1 = dao.read();
            assertEquals(board, board1);
            assertNotSame(board, board1);
        }

        try (JdbcGameOfLifeBoardDao dao = new JdbcGameOfLifeBoardDao("ty")) {
            assertThrows(DaoJdbcException.class, () -> dao.write(board));
        }

    }
}
