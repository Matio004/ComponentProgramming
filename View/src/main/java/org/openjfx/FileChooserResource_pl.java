package org.openjfx;

import javafx.stage.FileChooser;

import java.util.ListResourceBundle;

public class FileChooserResource_pl extends ListResourceBundle {

    @Override
    protected Object[][] getContents() {
        return new Object[][] {
                {"read", "Wczytaj planszę"},
                {"write", "Zapisz planszę"},
                {"file", new FileChooser.ExtensionFilter("Wszystkie pliki", "*.*")},
                {"file1", new FileChooser.ExtensionFilter("Serializowany obiekt", "*.ser")}
        };
    }
}
