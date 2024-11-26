package org.example.observer;

import java.util.HashSet;

public abstract class Subject {
    private final HashSet<Observer> observers = new HashSet<>();

    /**
     * Attach new observer to the list of observers.
     *
     * @param observer observer
     * @throws NullPointerException on attach null
     */
    public void attach(Observer observer) throws NullPointerException {
        if (observer == null) {
            throw new NullPointerException("You can not attach null reference!");
        }
        observers.add(observer);
    }

    /**
     * Detach observer from the list if the given name is equal to the name of the observer.
     *
     * @param name name
     */
    public void detach(String name) {
        observers.removeIf((object) -> name.equals(object.getName()));
    }

    /**
     * Notifies observers.
     */
    public void notifyObservers() {
        for (Observer observer: observers) {
            observer.update(this);
        }
    }
}
