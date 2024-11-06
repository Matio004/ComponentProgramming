package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ObserverTest {

    @Test
    void testAttach() {
        GameOfLifeBoard subject = new GameOfLifeBoard(5, 5, new PlainGameOfLifeSimulator());
        GameOfLifeBoard mirror = new GameOfLifeBoard(5, 5, new PlainGameOfLifeSimulator());
        MirrorObserver observer = new MirrorObserver("test", mirror);

        subject.attach(observer);

        assertNotEquals(subject, mirror);

        subject.doSimulationStep();
        assertEquals(subject, mirror);
    }

    @Test
    void testDetach() {
        GameOfLifeBoard subject = new GameOfLifeBoard(5, 5, new PlainGameOfLifeSimulator());
        GameOfLifeBoard mirror = new GameOfLifeBoard(5, 5, new PlainGameOfLifeSimulator());
        MirrorObserver observer = new MirrorObserver("test", mirror);

        subject.attach(observer);

        assertNotEquals(subject, mirror);

        subject.doSimulationStep();
        assertEquals(subject, mirror);

        subject.detach("test");
        subject.doSimulationStep();

        assertNotEquals(subject, mirror);
    }

    @Test
    void testNotifyObservers() {
        GameOfLifeBoard subject = new GameOfLifeBoard(5, 5, new PlainGameOfLifeSimulator());
        GameOfLifeBoard mirror = new GameOfLifeBoard(5, 5, new PlainGameOfLifeSimulator());
        MirrorObserver observer = new MirrorObserver("test", mirror);

        subject.attach(observer);

        assertNotEquals(subject, mirror);

        subject.notifyObservers();
        assertEquals(subject, mirror);
    }
}