package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class GameOfLifeCellTest {
    GameOfLifeCell cell;
    GameOfLifeCell cell1;

    @Test
    void testGetCellValue() {
        cell = new GameOfLifeCell(true);
        assertTrue(cell.getCellValue());

        cell = new GameOfLifeCell(false);
        assertFalse(cell.getCellValue());
    }

    @Test
    void testNextState() {
        cell = new GameOfLifeCell(true);
        cell.setNeighbours(new GameOfLifeCell[0]);

        assertFalse(cell.nextState());

        cell.setNeighbours(new GameOfLifeCell[]{
                new GameOfLifeCell(true),
                new GameOfLifeCell(true),
        });
        assertTrue(cell.nextState());

        cell = new GameOfLifeCell(false);
        cell.setNeighbours(new GameOfLifeCell[]{
                new GameOfLifeCell(true),
                new GameOfLifeCell(true),
        });
        assertFalse(cell.nextState());

        cell.setNeighbours(new GameOfLifeCell[]{
                new GameOfLifeCell(true),
                new GameOfLifeCell(true),
                new GameOfLifeCell(true),
        });
        assertTrue(cell.nextState());

        cell.setNeighbours(new GameOfLifeCell[]{
                new GameOfLifeCell(true),
                new GameOfLifeCell(true),
                new GameOfLifeCell(true),
                new GameOfLifeCell(true),
        });

        assertFalse(cell.nextState());
    }

    @Test
    void testUpdateState() {
        cell = new GameOfLifeCell(true);
        assertEquals(cell, new GameOfLifeCell(true));

        cell.updateState(false);
        assertEquals(cell, new GameOfLifeCell(false));
    }

    @Test
    void testEqualsSameObjects() {
        cell = new GameOfLifeCell(true);
        cell1 = cell;
        assertEquals(cell, cell1);
    }

    @Test
    public void testEqualsNull() {
        cell = new GameOfLifeCell(true);
        assertNotEquals(cell, null);
    }

    @Test
    public void testEqualsOtherClass() {
        cell = new GameOfLifeCell(true);
        assertNotEquals(cell, new Object());
    }

    @Test
    public void testEquals() {
        cell = new GameOfLifeCell(true);
        cell1 = new GameOfLifeCell(true);

        assertEquals(cell, cell1);

        cell1 = new GameOfLifeCell(false);
        assertNotEquals(cell, cell1);
    }

    @Test
    void testHashCode() {
        cell = new GameOfLifeCell(true);
        cell1 = new GameOfLifeCell(true);

        assertEquals(cell.hashCode(), cell1.hashCode());

        cell1 = new GameOfLifeCell(false);
        assertNotEquals(cell.hashCode(), cell1.hashCode());
    }

    @Test
    void testToString() {
        cell = new GameOfLifeCell(true);

        assertTrue(cell.toString().contains("value=true"));
    }
}