package org.example;
import java.util.ArrayList;
import java.util.List;

public class MirrorSubject implements Subject {
    private final List<Observer> observers = new ArrayList<>();

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(String name) {
        observers.removeIf(observer -> observer.getName().equals(name));
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }
}
