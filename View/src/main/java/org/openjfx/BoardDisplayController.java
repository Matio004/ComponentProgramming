package org.openjfx;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import org.example.Dao;
import org.example.FileGameOfLifeBoardDao;
import org.example.GameOfLifeBoard;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;
import java.io.File;

public class BoardDisplayController extends AbstractController {
    @FXML
    public VBox cellBoard;
    @FXML
    public Button config;
    @FXML
    public Button nextStep;
    @FXML
    public Button saveButton;

    private GameOfLifeBoard board;

    /**
     * @param url
     * @param resourceBundle
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        reloadText();
    }

    private void reloadText() {
        ResourceBundle resourceBundle = LanguageSelector.getResourceBundle("BoardDisplayForm");
        config.setText(resourceBundle.getString("config"));
        saveButton.setText(resourceBundle.getString("save"));
        nextStep.setText(resourceBundle.getString("nextStep"));
    }

    @FXML
    public void onConfigPressed() {
        Navigator.switchPage(ConfigController.class, getStage(), board);
    }

    @FXML
    public void onNextStepPressed() {
        board.doSimulationStep();
    }

    @FXML
    public void onSavePressed() {
        FileChooser fileChooser = new FileChooser();
        File file = fileChooser.showSaveDialog(getStage());
        try (FileGameOfLifeBoardDao dao = new FileGameOfLifeBoardDao(file.toString())) {
            dao.write(board);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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
