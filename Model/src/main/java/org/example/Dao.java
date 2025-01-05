package org.example;

import org.example.exceptions.DaoException;

public interface Dao<T> extends AutoCloseable {

    /**
     * Reads object from stream.
     * @return object T
     * @throws DaoException if an I/ O error occurs while reading stream header
     */
    T read() throws DaoException;

    /**
     * Writes object to stream.
     * @param obj object
     * @throws DaoException if an I/ O error occurs while writing stream header
     */
    void write(T obj) throws DaoException;

    @Override
    default void close() throws DaoException {

    }
}
