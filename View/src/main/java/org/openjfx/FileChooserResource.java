package org.openjfx;

import javafx.stage.FileChooser;

import java.util.ListResourceBundle;

public class FileChooserResource extends ListResourceBundle {

    @Override
    protected Object[][] getContents() {
        return new Object[][] {
                {"read", "Read board"},
                {"write", "Write board"},
                {"file", new FileChooser.ExtensionFilter("All files", "*.*")},
                {"file1", new FileChooser.ExtensionFilter("Serialized object", "*.ser")}
        };
    }
}
