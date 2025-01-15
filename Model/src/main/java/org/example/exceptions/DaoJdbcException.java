package org.example.exceptions;

public class DaoJdbcException extends DaoException {
    public static final String DATABASE_CONNECTION_ERROR = "database_connection_error";
    public static final String DATABASE_COMMIT_ERROR = "database_commit_error";
    public static final String QUERY_ERROR = "query_error";
    public static final String CONNECTION_CLOSE_ERROR = "connection_close_error";

    public DaoJdbcException(String key) {
        super(key);
    }

    public DaoJdbcException(String key, Throwable cause) {
        super(key, cause);
    }
}

