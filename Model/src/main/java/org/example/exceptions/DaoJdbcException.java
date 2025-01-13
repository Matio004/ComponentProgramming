package org.example.exceptions;

public class DaoJdbcException extends ApplicationException {
    public static final String DATABASE_ERROR = "database_error";

    public DaoJdbcException(String key) {
        super(key);
    }

    public DaoJdbcException(String key, Throwable cause) {
        super(key, cause);
    }
}

