package org.example.observer;

public interface Observer {

    /**
     * Updates the state of the observer.
     *
     * @param subject reference to observed object
     */
    void update(Subject subject);

    /**
     * Get the name of the given observer.
     *
     * @return the name of the observer
     */
    String getName();


}
