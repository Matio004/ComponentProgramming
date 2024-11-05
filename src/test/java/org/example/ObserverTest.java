package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.security.auth.Subject;

import static org.junit.jupiter.api.Assertions.*;

public class ObserverTest {
    /**
     * Tests the name getter.
     */
    @Test
    public void testGetName() {
        String name = "test";
        MirrorObserver observer = new MirrorObserver(name, new GameOfLifeBoard(3,3, new PlainGameOfLifeSimulator()));

        assertEquals(name, observer.getName());
    }

    /**
     * Tests the board getter.
     */
    @Test
    public void getBoard(){

        GameOfLifeBoard testBoard = new GameOfLifeBoard(3,3, new PlainGameOfLifeSimulator());
        MirrorObserver observer = new MirrorObserver("test", testBoard);
        assertEquals(testBoard, observer.getBoard());
    }

    /**
     * Tests the u
     */
    @Test
    public void testUpdate() {
        boolean[] testBoard = new boolean[]{
                false, true, false,
                false, false, false,
                true, false, true
        };

        PlainGameOfLifeSimulator sim = new PlainGameOfLifeSimulator();
        GameOfLifeBoard observedBoard = new GameOfLifeBoard(testBoard,3,3, sim);
        MirrorObserver observer = new MirrorObserver("test", observedBoard);
        observedBoard.attach(observer);

        observedBoard.set(0,0, true);
        observedBoard.set(2,2, false);

        observer.update(observedBoard);

        assertTrue(observer.getBoard().get(0,0).getCellValue());
        assertFalse(observer.getBoard().get(2,2).getCellValue());

        assertTrue(observer.getBoard().get(0,1).getCellValue());
        assertFalse(observer.getBoard().get(0,2).getCellValue());
        }



    }
