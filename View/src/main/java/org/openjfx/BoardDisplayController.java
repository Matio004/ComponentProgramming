package org.openjfx;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.example.GameOfLifeBoard;

import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;

public class BoardDisplayController extends AbstractController {
    @FXML
    public VBox cellBoard;
    @FXML
    public Button config;
    @FXML
    public Button nextStep;

    private GameOfLifeBoard board;

    /**
     * @param url
     * @param resourceBundle
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    @FXML
    public void onConfigPressed() {
        Navigator.switchPage(ConfigController.class, getStage(), board);
    }

    @FXML
    public void onNextStepPressed() {
        board.doSimulationStep();
    }

    @Override
    public void setup(GameOfLifeBoard board) {
        Objects.requireNonNull(board);
        this.board = board;
        for (int i = 0; i < board.getHeight(); i++) {
            HBox row = new HBox();
            for (int j = 0; j < board.getWidth(); j++) {
                row.getChildren().add(new Cell(board.get(i, j)));
            }
            cellBoard.getChildren().add(row);
        }
    }
}
