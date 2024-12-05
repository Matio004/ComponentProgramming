package org.openjfx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class GameOfLifeApp extends Application {
    private Stage stage;
    private Scene config;

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        this.stage = stage;
        config = new GameOfLifeConfigScreen(this).createScene();
        stage.setScene(config);
        stage.show();
    }

    public void setScene(Scene scene) {
        stage.setScene(scene);
    }

    public void toConfig() {
        stage.setScene(config);
    }
}
