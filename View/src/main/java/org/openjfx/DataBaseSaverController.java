package org.openjfx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import org.example.Dao;
import org.example.GameOfLifeBoard;
import org.example.GameOfLifeBoardDaoFactory;
import org.example.exceptions.DaoJdbcException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class DataBaseSaverController extends AbstractController {

    @FXML
    public TextField boardName;

    private final Logger logger = LoggerFactory.getLogger(DataBaseSaverController.class);

    private GameOfLifeBoard board;

    @Override
    public void setup(GameOfLifeBoard board) {
        this.board = board;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    @FXML
    public void saveBoard() {
        try (Dao<GameOfLifeBoard> dao = GameOfLifeBoardDaoFactory.getJdbcDao(boardName.getText())) {
            dao.write(board);
        } catch (DaoJdbcException e) {
            logger.error(e.getLocalizedMessage());
        }
        Navigator.switchPage(BoardDisplayController.class, getStage(), board);
    }

    @FXML
    public void onExit() {
        Navigator.switchPage(BoardDisplayController.class, getStage(), board);
    }
}
