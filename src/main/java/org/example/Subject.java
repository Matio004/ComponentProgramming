package org.example;

import java.util.ArrayList;

public abstract class Subject {
    private final ArrayList<Observer> observers = new ArrayList<>();

    /**
     * Attach new observer to the list of observers.
     *
     * @param observer observer
     */
    public void attach(Observer observer) {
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
