package org.example.exceptions;

import java.util.Locale;
import java.util.ResourceBundle;

public class ApplicationException extends RuntimeException {
    private static final String bundleName = "messages";
    private static ResourceBundle messages = ResourceBundle.getBundle(bundleName, Locale.ROOT);

    public ApplicationException(String message) {
        super(messages.getString(message));
    }

    public ApplicationException(String message, Throwable cause) {
        super(messages.getString(message), cause);
    }

    public static void setLocale(Locale locale) {
        ApplicationException.messages = ResourceBundle.getBundle(bundleName, locale);
    }
}
