package org.example;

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
        try (JdbcGameOfLifeBoardDao dao = new JdbcGameOfLifeBoardDao("xyzy")) {
            dao.write(board);
            assertEquals(board, dao.read());
        }

    }
}
