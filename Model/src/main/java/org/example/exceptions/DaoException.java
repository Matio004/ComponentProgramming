package org.example.exceptions;

import java.util.ResourceBundle;

public class DaoException extends ApplicationException {
  private static final ResourceBundle messages = ResourceBundle.getBundle("messages");
    public DaoException(String key) {
      super(messages.getString(key));
    }

    public DaoException(String key, Throwable cause) {
      super(messages.getString(key), cause);
    }
}
