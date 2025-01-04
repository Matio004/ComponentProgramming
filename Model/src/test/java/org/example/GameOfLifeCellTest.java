package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class GameOfLifeCellTest {
    GameOfLifeCell cell;
    GameOfLifeCell cell1;

    /**
     * Tests the cell value getter.
     */
    @Test
    void testGetValue() {
        cell = new GameOfLifeCell(true);
        assertTrue(cell.getValue());

        cell = new GameOfLifeCell(false);
        assertFalse(cell.getValue());
    }

    /**
     * Tests the following rules:
     * <ul>
     *     <li>A dead cell with exactly three living neighbors becomes alive in the next step</li>
     *     <li>a living cell with two or three living neighbors remains alive</li>
     *     <li>a living cell with only one neighbor dies from loneliness</li>
     *     <li>a living cell with more than three neighbors dies from crowding</li>
     * </ul>
     */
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

    /**
     * Test if incorrect length of neighbors causes exception to be thrown.
     */
    @Test
    void testSetNeighbors() {
        cell = new GameOfLifeCell(true);

        assertThrows(
                ArrayStoreException.class, () -> cell.setNeighbours(
                        new GameOfLifeCell[]{
                                new GameOfLifeCell(true), new GameOfLifeCell(true),
                                new GameOfLifeCell(true), new GameOfLifeCell(true),
                                new GameOfLifeCell(true), new GameOfLifeCell(true),
                                new GameOfLifeCell(true), new GameOfLifeCell(true),
                                new GameOfLifeCell(true)
                        }
                )
        );

        assertDoesNotThrow(
                () -> cell.setNeighbours(
                        new GameOfLifeCell[]{
                                new GameOfLifeCell(true), new GameOfLifeCell(true),
                                new GameOfLifeCell(true), new GameOfLifeCell(true),
                                new GameOfLifeCell(true), new GameOfLifeCell(true),
                                new GameOfLifeCell(true), new GameOfLifeCell(true)
                        }
                )
        );
    }

    /**
     * Test update state setter.
     */
    @Test
    void testUpdateState() {
        cell = new GameOfLifeCell(true);
        assertEquals(new GameOfLifeCell(true), cell);

        cell.updateState(false);
        assertEquals(new GameOfLifeCell(false), cell);
    }

    /**
     * Tests the equality of two references to the same object.
     */
    @Test
    void testEqualsSameObjects() {
        cell = new GameOfLifeCell(true);
        cell1 = cell;
        assertEquals(cell, cell1);
    }

    /**
     * Tests whether the null reference is passed.
     */
    @Test
    public void testEqualsNull() {
        cell = new GameOfLifeCell(true);
        assertNotEquals(cell, null);
    }

    /**
     * Tests whether the instance of another class is passed.
     */
    @Test
    public void testEqualsOtherClass() {
        cell = new GameOfLifeCell(true);
        assertNotEquals(cell, new Object());
    }

    /**
     * Compares GameOfLifeCellBox with GameOfLifeCellBox.
     */
    @Test
    public void testEquals() {
        cell = new GameOfLifeCell(true);
        cell1 = new GameOfLifeCell(true);
        assertEquals(cell, cell1);

        cell1 = new GameOfLifeCell(false);
        assertNotEquals(cell, cell1);
    }

    /**
     * Testing that hashes for the objects having the same attributes are equal.
     * Testing that hashes for the objects having different attributes are different.
     */
    @Test
    void testHashCode() {
        cell = new GameOfLifeCell(true);
        cell1 = new GameOfLifeCell(true);
        assertEquals(cell.hashCode(), cell1.hashCode());

        cell1 = new GameOfLifeCell(false);
        assertNotEquals(cell.hashCode(), cell1.hashCode());
    }

    /**
     * Test if equal objects have equal hash codes.
     * Test if not equal objects have not equal hash codes.
     */
    @Test
    void testEqualsHashCoherence() {
        cell = new GameOfLifeCell(true);
        cell1 = new GameOfLifeCell(true);

        assertTrue(cell.equals(cell1) && cell.hashCode() == cell1.hashCode());
        assertTrue(
                cell.hashCode() == cell1.hashCode() &&
                        cell.equals(cell1)
        );
    }

    /**
     * Testing toString method
     */
    @Test
    void testToString() {
        cell = new GameOfLifeCell(true);
        assertDoesNotThrow(() -> cell.toString());
    }

    /**
     * sgn(x.compareTo(y)) == -sgn(y.compareTo(x)).
     * x.compareTo(y) must throw an exception if y.compareTo(x) throws an exception.
     */
    @Test
    void testCompareTo0() {
        cell = new GameOfLifeCell(true);

        assertThrows(NullPointerException.class, () -> cell.compareTo(cell1));
        assertThrows(NullPointerException.class, () -> cell1.compareTo(cell));

        cell1 = new GameOfLifeCell(false);

        assertEquals(cell.compareTo(cell1), -cell1.compareTo(cell));
    }

    /**
     * x.compareTo(y)==0 implies that sgn(x.compareTo(z)) == sgn(y.compareTo(z)).
     */
    @Test
    void testCompareTo1() {
        cell = new GameOfLifeCell(true);
        cell1 = new GameOfLifeCell(true);
        GameOfLifeCell cell2 = new GameOfLifeCell(false);

        if (cell.compareTo(cell1) == 0) {
            assertEquals(cell.compareTo(cell2), cell1.compareTo(cell2));
        }

        cell = new GameOfLifeCell(true);
        cell1 = new GameOfLifeCell(false);
        cell2 = new GameOfLifeCell(false);

        if (cell.compareTo(cell1) != 0) {
            assertNotEquals(cell.compareTo(cell2), cell1.compareTo(cell2));
        }
    }

    /**
     * Strictly recommended, but not required (x.compareTo(y)==0) == (x.equals(y)).
     */
    @Test
    void testCompareTo2() {
        cell = new GameOfLifeCell(true);
        cell1 = new GameOfLifeCell(true);

        assertEquals(cell.equals(cell1), cell.compareTo(cell1) == 0);

        cell1 = new GameOfLifeCell(false);
        assertEquals(cell.equals(cell1), cell.compareTo(cell1) == 0);
    }

    /**
     * Test the equality of values in cloned cells
     */
    @Test
    void testClone() {
        cell = new GameOfLifeCell(false);
        cell1 = cell.clone();
        assertEquals(cell, cell1);
        cell1.updateState(true);
        assertNotEquals(cell, cell1);
    }

    /**
     * Tests if updating state of observed object triggers change.
     */
    @Test
    void testObserver() {
        cell = new GameOfLifeCell(false);
        cell1 = new GameOfLifeCell(false);
        cell.addValueListener(evt -> cell1.updateState((Boolean) evt.getNewValue()));
        assertFalse(cell.getValue());
        assertFalse(cell1.getValue());
        cell.updateState(true);
        assertTrue(cell.getValue());
        assertTrue(cell1.getValue());
        cell.updateState(false);
        assertFalse(cell.getValue());
        assertFalse(cell1.getValue());
    }
}