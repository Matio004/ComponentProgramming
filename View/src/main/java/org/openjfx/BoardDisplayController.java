package org.openjfx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import org.example.Dao;
import org.example.FileGameOfLifeBoardDaoDecorator;
import org.example.GameOfLifeBoard;
import org.example.exceptions.DaoException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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

    private GameOfLifeBoard originalBoard;

    private final Logger logger = LoggerFactory.getLogger(BoardDisplayController.class);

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

    @FXML
    public void onSavePressed() {
        ResourceBundle bundle = ResourceBundle.getBundle(
                "org.openjfx.FileChooserResource", Navigator.getLocale()
        );

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(bundle.getString("write"));
        fileChooser.getExtensionFilters().addAll(
                (FileChooser.ExtensionFilter) bundle.getObject("file"),
                (FileChooser.ExtensionFilter) bundle.getObject("file1")
        );
        File file = fileChooser.showSaveDialog(getStage());
        if (file != null) {
            try (Dao<GameOfLifeBoard> dao = new FileGameOfLifeBoardDaoDecorator(originalBoard, file.toString())) {
                dao.write(board);
                logger.info("Board saved to: {}", file);
            } catch (DaoException e) {
                logger.error(e.getLocalizedMessage());
            }
        } else {
            logger.warn("Save canceled");
        }
    }

    @Override
    public void setup(GameOfLifeBoard board) {
        Objects.requireNonNull(board);
        logger.info("New board loaded: {}", board);

        this.board = board;
        originalBoard = board.clone();
        for (int i = 0; i < board.getHeight(); i++) {
            HBox row = new HBox();
            for (int j = 0; j < board.getWidth(); j++) {
                row.getChildren().add(new Cell(board.get(i, j)));
            }
            cellBoard.getChildren().add(row);
        }
    }

    public void onDbSavePressed() {
        Navigator.switchPage(DataBaseSaverController.class, getStage(), board);
    }
}
