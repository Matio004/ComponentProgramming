package org.example.exceptions;

public class InvalidDensityException extends ApplicationException
{
    public static final String INVALID_DENSITY = "invalid_density";

    public InvalidDensityException(String message) {
      super(message);
    }

    public InvalidDensityException(String message, Throwable cause) {
      super(message, cause);
    }
}
