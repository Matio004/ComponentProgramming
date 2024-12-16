package org.openjfx;

import javafx.fxml.Initializable;
import javafx.stage.Stage;
import org.example.GameOfLifeBoard;

import java.net.URL;
import java.util.ResourceBundle;

public abstract class AbstractController implements Initializable {
    private Stage stage;

    public Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public abstract void setup(GameOfLifeBoard board);
}
