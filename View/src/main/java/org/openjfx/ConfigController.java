package org.openjfx;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import org.example.Density;


import java.net.URL;
import java.util.ResourceBundle;

public class ConfigController implements Initializable {
    @FXML
    public TextField width;
    @FXML
    public TextField height;
    @FXML
    public ChoiceBox<Density> density;
    @FXML
    public Button simulate;

    /**
     * @param url
     * @param resourceBundle
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        density.getItems().addAll(Density.values());
        density.setValue(Density.MEDIUM);
    }

}
