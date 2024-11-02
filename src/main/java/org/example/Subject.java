package org.example;

public interface Subject {
    /**
     *
     * @param observer
     */
    void attach(Observer observer);

    /**
     *
     * @param name
     */
    void detach(String name);

    /**
     *
     */
    void notifyObservers();
}
