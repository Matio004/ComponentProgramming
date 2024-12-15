/*
package org.openjfx;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import org.example.Density;
import org.example.GameOfLifeBoard;
import org.example.PlainGameOfLifeSimulator;

public class GameOfLifeConfigScreen {

    private final TextField widthField = new TextField();
    private final TextField heightField = new TextField();
    private final ComboBox<Density> densityComboBox = new ComboBox<>();
    private final Button startButton = new Button("Start Simulation");

    private final GameOfLifeApp parent;

    public GameOfLifeConfigScreen(GameOfLifeApp parent) {
        this.parent = parent;
    }

    public Scene createScene() {
        // Setting up the controls for the first scene
        widthField.setPromptText("Width (4-20)");
        heightField.setPromptText("Height (4-20)");
        densityComboBox.getItems().setAll(Density.values());

        startButton.setOnAction(e -> startSimulation());

        VBox layout = new VBox(10);
        layout.getChildren().addAll(
                new Label("Board Width:"), widthField,
                new Label("Board Height:"), heightField,
                new Label("Density:"), densityComboBox,
                startButton
        );

        return new Scene(layout, 600, 600);

    }

    private void startSimulation() {
        try {
            int width = Integer.parseInt(widthField.getText());
            int height = Integer.parseInt(heightField.getText());

            if (width < 4 || width > 20 || height < 4 || height > 20) {
                showAlert("Invalid Input", "Width and height must be between 4 and 20.");
                return;
            }

            Density density = densityComboBox.getValue();
            if (density == null) {
                showAlert("Invalid Input", "Please select a density level.");
                return;
            }

            // Create the GameOfLifeBoard object and pass it to the next scene
            GameOfLifeBoard board = new GameOfLifeBoard(width, height, new PlainGameOfLifeSimulator());
            density.setDensity(board);
            showGameBoardScene(board);

        } catch (NumberFormatException ex) {
            showAlert("Invalid Input", "Please enter valid numbers for width and height.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showGameBoardScene(GameOfLifeBoard board) {
        GameOfLifeBoardScreen boardScreen = new GameOfLifeBoardScreen(board, parent);
        Scene boardScene = boardScreen.createBoardScene();
        parent.setScene(boardScene);
    }
}
*/
