package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameOfLifeCellBoxTest {
    GameOfLifeCellBox box;
    GameOfLifeCellBox box1;

    @Test
    void testAppend() {
        box = new GameOfLifeCellBox(2);
        assertEquals(0, box.countAliveCells());
        box.append(new GameOfLifeCell(true));

        assertEquals(1, box.countAliveCells());

        box.append(new GameOfLifeCell(true));

        assertEquals(2, box.countAliveCells());
    }

    @Test
    void testCountAliveCells() {
        box = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });
        assertEquals(3, box.countAliveCells());
    }

    @Test
    void testCountDeadCells() {
        box = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });
        assertEquals(2, box.countDeadCells());
    }
}