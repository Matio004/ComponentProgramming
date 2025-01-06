package org.example.exceptions;


public class DaoException extends ApplicationException {
  public static final String READ_ERROR = "read_error";
  public static final String WRITE_ERROR = "write_error";
  public static final String NO_CLASS_ERROR = "no_class_error";

    public DaoException(String key) {
      super(key);
    }

    public DaoException(String key, Throwable cause) {
      super(key, cause);
    }
}
