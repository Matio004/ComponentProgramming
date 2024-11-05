package org.example;

public interface Subject {
    /**
     * Attaches the name to the subject.
     *
     * @param observer observer
     */
    void attach(Observer observer);

    /**
     * Detaches the name from the subject
     *
     * @param name name
     */
    void detach(String name);

    /**
     * Notifies observers.
     */
    void notifyObservers();
}
