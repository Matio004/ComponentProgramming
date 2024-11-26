package org.example;

import java.io.IOException;

public interface Dao<T> extends AutoCloseable {

    /**
     * Reads object from stream.
     * @return object T
     * @throws IOException if an I/ O error occurs while reading stream header
     * @throws ClassNotFoundException Class of a serialized object cannot be found
     */
    T read() throws IOException, ClassNotFoundException;

    /**
     * Writes object to stream.
     * @param obj object
     * @throws IOException if an I/ O error occurs while writing stream header
     */
    void write(T obj) throws IOException;
}
