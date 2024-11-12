package org.example.observer;

import org.example.GameOfLifeBoard;
import org.example.PlainGameOfLifeSimulator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MirrorObserverTest {

    /**
     * Tests the constructor of MirrorObserver verifying:
     * - NullPointerException thrown if the GameOfLifeBoard parameter is null
     * - The exception is not thrown if the provided GameOfLifeBoard instance is valid
     */
    @Test
    void testMirrorObserver() {
        assertThrows(NullPointerException.class, () -> new MirrorObserver("test", null));
        assertDoesNotThrow(() -> new MirrorObserver(
                "test", new GameOfLifeBoard(1, 1, 1, new PlainGameOfLifeSimulator())
                )
        );
    }
}