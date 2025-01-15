package org.openjfx;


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

public class DataBaseLoaderController extends AbstractController {

    @FXML
    public TextField boardName;

    private final Logger logger = LoggerFactory.getLogger(DataBaseLoaderController.class);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    @FXML
    public void loadBoard() {
        try (Dao<GameOfLifeBoard> dao = GameOfLifeBoardDaoFactory.getJdbcDao(boardName.getText())) {
            Navigator.switchPage(BoardDisplayController.class, getStage(), dao.read());
        } catch (DaoJdbcException e) {
            logger.error(e.getLocalizedMessage());
            Navigator.switchPage(ConfigController.class, getStage(), null);
        }
    }

    @Override
    public void setup(GameOfLifeBoard board) {

    }

    public void onExit() {
        Navigator.switchPage(ConfigController.class, getStage(), null);
    }
}
