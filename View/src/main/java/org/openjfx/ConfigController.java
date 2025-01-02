package org.openjfx;

import javafx.fxml.FXML;


import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.scene.control.Alert.AlertType;
import javafx.util.StringConverter;
import org.example.Density;
import org.example.FileGameOfLifeBoardDao;
import org.example.GameOfLifeBoard;
import org.example.PlainGameOfLifeSimulator;
import org.example.exceptions.DaoException;
import org.example.exceptions.InvalidDensityException;

import java.io.File;
import java.io.IOException;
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
    @FXML
    public Label authors;
    @FXML
    private Label author1Label;
    @FXML
    private Label author2Label;

    private GameOfLifeBoard board;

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

        ResourceBundle authorsResources = ResourceBundle.getBundle(
                "org.openjfx.AuthorsResource", Navigator.getLocale()
        );
        authors.setText(authorsResources.getString("authors"));
        author1Label.setText(authorsResources.getString("author1"));
        author2Label.setText(authorsResources.getString("author2"));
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
        FileChooser fileChooser = new FileChooser();
        File file = fileChooser.showOpenDialog(getStage());

        if (file != null) {
            try (FileGameOfLifeBoardDao dao = new FileGameOfLifeBoardDao(file.toString())) {
                Navigator.switchPage(BoardDisplayController.class, getStage(), dao.read());
            } catch (IOException e) {
                throw new DaoException(DaoException.READ_ERROR, e);
            }
        }
    }

    @FXML
    public void onSimulationPressed() {
        try {
            int widthValue = Integer.parseInt(width.getText());
            int heightValue = Integer.parseInt(height.getText());
            if (widthValue < 4 || widthValue > 20 || heightValue < 4 || heightValue > 20) {
                showErrorPopup();
                return;
            }
            board = new GameOfLifeBoard(widthValue, heightValue, new PlainGameOfLifeSimulator());
            density.getValue().setDensity(board);
            Navigator.switchPage(BoardDisplayController.class, getStage(), board);
        } catch (NumberFormatException ignore) {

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
}
