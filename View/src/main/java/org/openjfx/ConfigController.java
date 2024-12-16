package org.openjfx;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import org.example.Density;
import org.example.GameOfLifeBoard;
import org.example.PlainGameOfLifeSimulator;


import java.awt.event.ActionEvent;
import java.net.URL;
import java.util.ResourceBundle;

public class ConfigController extends AbstractController {
    @FXML
    public TextField width;
    @FXML
    public TextField height;
    @FXML
    public ChoiceBox<Density> density;
    @FXML
    public Button simulate;

    private GameOfLifeBoard board;

    /**
     * @param url
     * @param resourceBundle
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        density.getItems().addAll(Density.values());
        density.setValue(Density.MEDIUM);
    }

    @FXML
    private void onSimulationPressed() {
        board = new GameOfLifeBoard(
                Integer.parseInt(width.getText()), Integer.parseInt(height.getText()), new PlainGameOfLifeSimulator()
        );
        density.getValue().setDensity(board);
        Navigator.switchPage(BoardDisplayController.class, getStage(), board);
    }

    /**
     * @param board
     */
    @Override
    public void setup(GameOfLifeBoard board) {
        this.board = board;
    }
}
