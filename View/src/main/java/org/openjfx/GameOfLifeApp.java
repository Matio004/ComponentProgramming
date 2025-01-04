package org.openjfx;

import javafx.application.Application;
import javafx.stage.Stage;

public class GameOfLifeApp extends Application {
    private static final String TITLE = "Game of Life";

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle(TITLE);
        Navigator.switchPage(ConfigController.class, stage, null);
    }
}
