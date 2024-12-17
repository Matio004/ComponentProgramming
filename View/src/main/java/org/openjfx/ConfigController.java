package org.openjfx;

import javafx.fxml.FXML;


import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import org.example.Density;
import org.example.FileGameOfLifeBoardDao;
import org.example.GameOfLifeBoard;
import org.example.PlainGameOfLifeSimulator;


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
    private ComboBox<String>languageSelector;

    private GameOfLifeBoard board;

    /**
     * @param url
     * @param resourceBundle
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        density.getItems().addAll(Density.values());
        density.setValue(Density.MEDIUM);
        languageSelector.getItems().addAll("English", "Polski", "Deutsch");
        languageSelector.setValue("English");
        languageSelector.setOnAction(event -> changeLanguage());
        reloadText();

    }
    private void changeLanguage() {
        String language = languageSelector.getValue();
        switch (language) {
            case "Polski":
                LanguageSelector.selectLanguage("pl");
                break;
            case "Deutsch":
                LanguageSelector.selectLanguage("de");
                break;
            case "English":
                LanguageSelector.selectLanguage("en");
                break;
        }
        reloadText();
    }
    private void reloadText() {
        ResourceBundle rb = LanguageSelector.getResourceBundle("ConfigForm");
        width.setPromptText(rb.getString("width_prompt"));
        height.setPromptText(rb.getString("height_prompt"));
        simulate.setText(rb.getString("simulate_button"));
        load.setText(rb.getString("load"));
    }


    @FXML
    public void onLoadPressed() {
        FileChooser fileChooser = new FileChooser();
        File file = fileChooser.showOpenDialog(getStage());

        try (FileGameOfLifeBoardDao dao = new FileGameOfLifeBoardDao(file.toString())) {
            Navigator.switchPage(BoardDisplayController.class, getStage(), dao.read());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onSimulationPressed() {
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
