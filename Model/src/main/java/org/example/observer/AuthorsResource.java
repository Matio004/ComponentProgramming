package org.example.observer;
import java.util.Enumeration;
import java.util.ResourceBundle;
import java.util.Vector;

public class AuthorsResource extends ResourceBundle {
    @Override
    protected Object handleGetObject(String key) {
        switch (key) {
            case "author1":
                return "Mateusz Kupis";
            case "author2":
                return "Maja Mejza";
            default:
                return null;
        }
    }

    @Override
    public Enumeration<String> getKeys() {
        Vector<String> keys = new Vector<>();
        keys.add("author1");
        keys.add("author2");
        return keys.elements();
    }
}
