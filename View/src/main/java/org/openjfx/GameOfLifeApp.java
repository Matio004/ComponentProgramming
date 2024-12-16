package org.openjfx;

import javafx.application.Application;
import javafx.stage.Stage;

public class GameOfLifeApp extends Application {
    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) {
        Navigator.switchPage(ConfigController.class, stage, null);
    }
}
