package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameOfLifeCellBoxTest {
    GameOfLifeCellBox box;
    GameOfLifeCellBox box1;

    /**
     * Checks if cell is added to box.
     */
    @Test
    void testAppend() {
        box = new GameOfLifeCellBox(2);
        assertEquals(0, box.countAliveCells());
        box.append(new GameOfLifeCell(true));

        assertEquals(1, box.countAliveCells());

        box.append(new GameOfLifeCell(true));

        assertEquals(2, box.countAliveCells());

        assertThrows(IndexOutOfBoundsException.class, ()->box.append(new GameOfLifeCell(false)));
    }

    /**
     * Checks if count of alive cells is correctly calculated.
     */
    @Test
    void testCountAliveCells() {
        box = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });
        assertEquals(3, box.countAliveCells());
    }

    /**
     * Checks if count of dead cells is correctly calculated.
     */
    @Test
    void testCountDeadCells() {
        box = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });
        assertEquals(2, box.countDeadCells());
    }

    /**
     * Two references to the same object.
     */
    @Test
    void testEqualsSameObjects() {
        box = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });
        box1 = box;
        assertEquals(box, box1);
    }

    /**
     * Tests whether null reference is passed.
     */
    @Test
    public void testEqualsNull() {
        box = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });
        assertNotEquals(box, null);
    }

    /**
     * Tests whether instance of another class is passed.
     */
    @Test
    public void testEqualsOtherClass() {
        box = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });
        assertNotEquals(box, new Object());
    }

    /**
     * Compares GameOfLifeCellBox with GameOfLifeCellBox.
     */
    @Test
    public void testEquals() {
        box = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });
        box1 = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });

        assertEquals(box, box1);

        box1 = new GameOfLifeCellBox(new boolean[]{
                false, true, true, false, false
        });
        assertNotEquals(box, box1);
    }

    /**
     * Compares row and column.
     */
    @Test
    public void testEqualsRowColumn() {
        box = new GameOfLifeColumn(new boolean[]{true, true, true, false, false});
        box1 = new GameOfLifeRow(new boolean[]{true, true, true, false, false});

        assertNotEquals(box, box1);
    }

    /**
     * Testing that hashes for the objects having the same attributes are equal.
     * Testing that hashes for the objects having different attributes are different.
     */
    @Test
    void testHashCode() {
        box = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });
        box1 = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });

        assertEquals(box.hashCode(), box1.hashCode());

        box1 = new GameOfLifeCellBox(new boolean[]{
                false, true, true, false, false
        });
        assertNotEquals(box.hashCode(), box1.hashCode());
    }

    /**
     * Test if equal objects have equal hash codes.
     * Test if not equal objects have not equal hash codes.
     */
    @Test
    void testEqualsHashCoherence() {
        box = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });
        box1 = new GameOfLifeCellBox(new boolean[]{
                true, true, true, false, false
        });

        assertTrue(box.equals(box1) && box.hashCode() == box1.hashCode());
        assertTrue(
                box.hashCode() == box1.hashCode() &&
                        box.equals(box1)
        );
    }

    @Test
    void testToString() {
        box = new GameOfLifeCellBox(new boolean[]{false, true});
        assertDoesNotThrow(() -> box.toString());
    }

    /**
     *
     * @throws CloneNotSupportedException
     */
    @Test
    void testClone() throws CloneNotSupportedException {


        GameOfLifeCellBox box = new GameOfLifeCellBox(new boolean[]{false, true, false});
        for (GameOfLifeCell cell : box.getCells()){
            cell.setNeighbours(new GameOfLifeCell[8]);
        }
        GameOfLifeCellBox clone = box.clone();

        assertNotSame(box, clone);

        for (int i = 0; i < box.getCells().size(); i++){
            //assertNotSame(box.getCells().get(i), clone.getCells().get(i)); ?
        }

        assertEquals(box.getIndex(), clone.getIndex());

        assertSame(box.countAliveCells(), clone.countAliveCells());
        assertEquals(box.countDeadCells(), clone.countDeadCells());
    }
}