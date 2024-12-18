package org.openjfx;

import java.security.interfaces.RSAKey;
import java.util.Locale;
import java.util.ResourceBundle;

public class LanguageSelector {
    private static Locale currentLocale = Locale.ENGLISH;
    private static ResourceBundle resourceBundle = ResourceBundle.getBundle("ConfigForm", currentLocale);

    /**
     * Zwraca odpowiedni język na podstawie przekazanego tagu
     * @param language - tag językowy np. "pl"
     */
    public static void selectLanguage(String language) {
        currentLocale = Locale.forLanguageTag(language);
    }

    /**
     *
     * @param formName - nazwa formy resource bundle (Config/BoardDisplay)
     * @return
     */
    public static ResourceBundle getResourceBundle(String formName) {
        return ResourceBundle.getBundle(formName, currentLocale);
    }

    public static Locale getCurrentLocale() {
        return currentLocale;
    }

    public static ResourceBundle getResourceBundle() {
        return resourceBundle;
    }
}
