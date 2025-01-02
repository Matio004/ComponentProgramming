package org.example.exceptions;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class DaoException extends ApplicationException {
  private static final ResourceBundle messages;
  public static final String READ_ERROR = "read_error";
  public static final String WRITE_ERROR = "write_error";

  static {
    Locale locale = Locale.getDefault();
    messages = ResourceBundle.getBundle("messages", locale);
  }

  @Override
  public String getLocalizedMessage() {
    String message;
    try {
      message = messages.getString(getMessage());
    } catch (MissingResourceException mre) {
      message = "No resource for " + getMessage() + "key";
    }

    return message;
  }
    public DaoException(String key) {
      super(messages.getString(key));
    }

    public DaoException(String key, Throwable cause) {
      super(messages.getString(key), cause);
    }
}
