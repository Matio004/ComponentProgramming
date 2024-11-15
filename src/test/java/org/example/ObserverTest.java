package org.example;

import org.example.observer.MirrorObserver;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ObserverTest {
    MirrorObserver observer;
    MirrorObserver observer1;

    /**
     * Checks if attached observer responds on notify.
     */
    @Test
    void testAttach() {
        GameOfLifeBoard subject = new GameOfLifeBoard(5, 5, 2, new PlainGameOfLifeSimulator());
        GameOfLifeBoard mirror = new GameOfLifeBoard(5, 5, 2, new PlainGameOfLifeSimulator());
        observer = new MirrorObserver("test", mirror);

        subject.attach(observer);

        assertNotEquals(subject, mirror);

        subject.doSimulationStep();
        assertEquals(subject, mirror);
    }

    /**
     * Tests that another observer with the same name as the one previously attached, cannot be attached to the same subject
     */
    @Test
    void testAttachNonUnique() {
        GameOfLifeBoard subject = new GameOfLifeBoard(5, 5, 2, new PlainGameOfLifeSimulator());
        GameOfLifeBoard mirror = new GameOfLifeBoard(5, 5, 2, new PlainGameOfLifeSimulator());
        GameOfLifeBoard mirror1 = new GameOfLifeBoard(5, 5, 2, new PlainGameOfLifeSimulator());
        observer = new MirrorObserver("test", mirror);
        observer1 = new MirrorObserver("test", mirror1);

        subject.attach(observer);
        subject.attach(observer1);

        subject.doSimulationStep();

        assertEquals(subject, mirror);
        assertNotEquals(subject, mirror1);
    }

    /**
     * On attach null throws NullPointerException.
     */
    @Test
    void testAttachNullPtr() {
        GameOfLifeBoard subject = new GameOfLifeBoard(5, 5, 2, new PlainGameOfLifeSimulator());
        assertThrows(NullPointerException.class, () -> subject.attach(null));
    }

    /**
     * Checks if detaching works.
     */
    @Test
    void testDetach() {
        GameOfLifeBoard subject = new GameOfLifeBoard(new boolean[]{
                false, false, false, false, false,
                false, false, false, false, false,
                false, true, true, true, false,
                false, false, false, false, false,
                false, false, false, false, false
        }, 5, 5, new PlainGameOfLifeSimulator());
        GameOfLifeBoard mirror = new GameOfLifeBoard(5, 5, 2, new PlainGameOfLifeSimulator());
        GameOfLifeBoard mirror1 = new GameOfLifeBoard(5, 5, 2, new PlainGameOfLifeSimulator());
        observer = new MirrorObserver("test", mirror);
        observer1 = new MirrorObserver("test1", mirror1);

        subject.attach(observer);
        subject.attach(observer1);

        subject.doSimulationStep();
        assertEquals(subject, mirror);
        assertEquals(subject, mirror1);

        subject.detach("test");
        subject.doSimulationStep();

        assertNotEquals(subject, mirror);
        assertEquals(subject, mirror1);
    }

    @Test
    void testNotifyObservers() {
        GameOfLifeBoard subject = new GameOfLifeBoard(5, 5, 2, new PlainGameOfLifeSimulator());
        GameOfLifeBoard mirror = new GameOfLifeBoard(5, 5, 2, new PlainGameOfLifeSimulator());
        observer = new MirrorObserver("test", mirror);

        subject.attach(observer);

        assertNotEquals(subject, mirror);

        subject.notifyObservers();
        assertEquals(subject, mirror);
    }

    /**
     * Checks if observers are notified on set.
     */
    @Test
    void testNotifyObserversOnSet() {
        GameOfLifeBoard subject = new GameOfLifeBoard(5, 5, 2, new PlainGameOfLifeSimulator());
        GameOfLifeBoard mirror = new GameOfLifeBoard(5, 5, 2, new PlainGameOfLifeSimulator());
        observer = new MirrorObserver("test", mirror);

        subject.attach(observer);

        assertNotEquals(subject, mirror);

        subject.set(0, 0, true);
        assertEquals(subject, mirror);
    }

    /**
     * Tests the equality of two references to the same object.
     */
    @Test
    void testEqualsSameObjects() {
        observer = new MirrorObserver(
                "test", new GameOfLifeBoard(1, 1, 1, new PlainGameOfLifeSimulator())
        );
        observer1 = observer;
        assertEquals(observer, observer1);
    }

    /**
     * Tests whether the null reference is passed.
     */
    @Test
    public void testEqualsNull() {
        observer = new MirrorObserver(
                "test", new GameOfLifeBoard(1, 1, 1, new PlainGameOfLifeSimulator())
        );
        assertNotEquals(null, observer);
    }

    /**
     * Tests whether the instance of another class is passed.
     */
    @Test
    public void testEqualsOtherClass() {
        observer = new MirrorObserver(
                "test", new GameOfLifeBoard(1, 1, 1, new PlainGameOfLifeSimulator())
        );
        assertNotEquals(new Object(), observer);
    }

    /**
     * Compares GameOfLifeCellBox with GameOfLifeCellBox.
     */
    @Test
    public void testEquals() {
        observer = new MirrorObserver(
                "test", new GameOfLifeBoard(1, 1, 1, new PlainGameOfLifeSimulator())
        );
        observer1 = new MirrorObserver(
                "test", new GameOfLifeBoard(1, 1, 1, new PlainGameOfLifeSimulator())
        );
        assertEquals(observer, observer1);

        observer1 = new MirrorObserver(
                "test1", new GameOfLifeBoard(1, 1, 1, new PlainGameOfLifeSimulator())
        );
        assertNotEquals(observer, observer1);
    }

    /**
     * Testing that hashes for the objects having the same attributes are equal.
     * Testing that hashes for the objects having different attributes are different.
     */
    @Test
    void testHashCode() {
        observer = new MirrorObserver(
                "test", new GameOfLifeBoard(1, 1, 1,new PlainGameOfLifeSimulator())
        );
        observer1 = new MirrorObserver(
                "test", new GameOfLifeBoard(1, 1, 1, new PlainGameOfLifeSimulator())
        );
        assertEquals(observer.hashCode(), observer1.hashCode());

        observer1 = new MirrorObserver(
                "test1", new GameOfLifeBoard(1, 1, 1, new PlainGameOfLifeSimulator())
        );
        assertNotEquals(observer.hashCode(), observer1.hashCode());
    }

    /**
     * Test if equal objects have equal hash codes.
     * Test if not equal objects have not equal hash codes.
     */
    @Test
    void testEqualsHashCoherence() {
        observer = new MirrorObserver(
                "test", new GameOfLifeBoard(1, 1, 1,new PlainGameOfLifeSimulator())
        );
        observer1 = new MirrorObserver(
                "test", new GameOfLifeBoard(1, 1, 1, new PlainGameOfLifeSimulator())
        );

        assertTrue(observer.equals(observer1) && observer.hashCode() == observer1.hashCode());
        assertTrue(
                observer.hashCode() == observer1.hashCode() &&
                        observer.equals(observer1)
        );

        observer1 = new MirrorObserver(
                "test1", new GameOfLifeBoard(1, 1, 1, new PlainGameOfLifeSimulator())
        );
        assertTrue(
                (!observer.equals(observer1)) &&
                        observer.hashCode() != observer1.hashCode()
        );
        assertTrue(
                observer.hashCode() != observer1.hashCode() &&
                        !observer.equals(observer1)
        );
    }
}