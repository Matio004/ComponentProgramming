package org.example;

public interface Observer {

    /**
     * Updates the state of the observer
     */
    void update(Subject subject);

    /**
     * Get the name of the given observer
     *
     * @return the name of the observer
     */
    String getName();

    GameOfLifeBoard getBoard();
}
