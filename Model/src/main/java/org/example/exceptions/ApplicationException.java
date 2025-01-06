package org.example.exceptions;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class ApplicationException extends RuntimeException {
    private static final String bundleName = "exceptions";
    private static ResourceBundle messages = ResourceBundle.getBundle(bundleName, Locale.ROOT);

    public ApplicationException(String message) {
        super(message);
    }

    public ApplicationException(String message, Throwable cause) {
        super(message, cause);
    }

    public static void setLocale(Locale locale) {
        ApplicationException.messages = ResourceBundle.getBundle(bundleName, locale);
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
}
