package org.openjfx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;


import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.scene.control.Alert.AlertType;
import javafx.util.StringConverter;
import org.example.*;
import org.example.exceptions.DaoException;
import org.example.exceptions.InvalidDensityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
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
    public Button load;
    @FXML
    public Button simulate;
    @FXML
    private ComboBox<String> languageSelector;

    private GameOfLifeBoard board;

    private final Logger logger = LoggerFactory.getLogger(ConfigController.class);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        density.setConverter(new StringConverter<>() {
            @Override
            public String toString(Density density) {
                return switch (density) {
                    case LOW -> "+";
                    case MEDIUM -> "++";
                    case HIGH -> "+++";
                };
            }

            @Override
            public Density fromString(String s) {
                return switch (s) {
                    case "+" -> Density.LOW;
                    case "++" -> Density.MEDIUM;
                    case "+++" -> Density.HIGH;
                    default -> throw new InvalidDensityException(InvalidDensityException.INVALID_DENSITY + s);
                };
            }
        });
        width.setTextFormatter(new TextFormatter<>(
                change -> {
                    if (!change.getText().matches("^[0-9]*")) {
                        change.setText("");
                    }
                    return change;
                })
        );
        height.setTextFormatter(new TextFormatter<>(change -> {
            if (!change.getText().matches("^[0-9]*")) {
                change.setText("");
            }
            return change;
        }));

        density.getItems().addAll(Density.values());
        density.setValue(Density.MEDIUM);

        languageSelector.getItems().addAll("English", "Polski");
        languageSelector.setValue(Navigator.getLang());
        languageSelector.setOnAction(ignore -> changeLanguage());
    }

    private void changeLanguage() {
        Navigator.setLang(languageSelector.getValue());
        Navigator.switchPage(ConfigController.class, getStage(), board);
    }

    private void showErrorPopup() {
        ResourceBundle resourceBundle = ResourceBundle.getBundle("ConfigForm", Navigator.getLocale());
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(resourceBundle.getString("error_title"));
        alert.setHeaderText(resourceBundle.getString("error_header"));
        alert.setContentText(resourceBundle.getString("error_message"));
        alert.showAndWait();
    }

    @FXML
    public void onLoadPressed() {
        ResourceBundle bundle = ResourceBundle.getBundle(
                "org.openjfx.FileChooserResource", Navigator.getLocale()
        );
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(bundle.getString("read"));
        fileChooser.getExtensionFilters().addAll(
                (FileChooser.ExtensionFilter) bundle.getObject("file"),
                (FileChooser.ExtensionFilter) bundle.getObject("file1")
        );
        File file = fileChooser.showOpenDialog(getStage());

        if (file != null) {
            try (Dao<GameOfLifeBoard> dao = GameOfLifeBoardDaoFactory.getFileDao(file.toString())) {
                Navigator.switchPage(BoardDisplayController.class, getStage(), dao.read());
            } catch (DaoException e) {
                logger.error(e.getLocalizedMessage());
            }
        } else {
            logger.warn("Load canceled");
        }
    }

    @FXML
    public void onSimulationPressed() {
        try {
            int widthValue = Integer.parseInt(width.getText());
            int heightValue = Integer.parseInt(height.getText());
            if (widthValue < 4 || widthValue > 20 || heightValue < 4 || heightValue > 20) {
                logger.warn("Size is not valid: {}x{}", widthValue, heightValue);
                showErrorPopup();
                return;
            }
            board = new GameOfLifeBoard(widthValue, heightValue, new PlainGameOfLifeSimulator());
            density.getValue().setDensity(board);
            logger.debug(
                    "Board created. Density, width and height set to: {}, {}, {}",
                    density.getValue(), widthValue, heightValue
            );
            Navigator.switchPage(BoardDisplayController.class, getStage(), board);
        } catch (NumberFormatException ignore) {
            logger.warn("Text is not a number: {}", width.getText());
        }
    }

    @Override
    public void setup(GameOfLifeBoard board) {
        this.board = board;
        if (board != null) {
            width.setText(String.valueOf(board.getWidth()));
            height.setText(String.valueOf(board.getHeight()));
        }
    }

    public void onLoadDbPressed() {
        Navigator.switchPage(DataBaseLoaderController.class, getStage(), null);
    }
}
