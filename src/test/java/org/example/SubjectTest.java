package org.example;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SubjectTest {

    @Test
    void testAttach() {
        MirrorSubject subject = new MirrorSubject();
        MirrorObserver observer = new MirrorObserver("test", new GameOfLifeBoard(3,3,new PlainGameOfLifeSimulator()));

        subject.attach(observer);
        assertTrue(subject.observers.contains(observer));

    }

    @Test
    void testDetach() {
        MirrorSubject subject = new MirrorSubject();
        MirrorObserver observer = new MirrorObserver("test", new GameOfLifeBoard(3,3,new PlainGameOfLifeSimulator()));
        subject.attach(observer);
        subject.detach(observer);
        assertFalse(subject.observers.contains(observer));
    }

    @Test
    void testNotifyObservers() {
        MirrorSubject subject = new MirrorSubject();
        MirrorObserver observer = new MirrorObserver("test", new GameOfLifeBoard(3,3,new PlainGameOfLifeSimulator()));
        subject.attach(observer);
        subject.notifyObservers();
        /...;
    }
}