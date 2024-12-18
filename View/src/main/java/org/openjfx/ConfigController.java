package org.openjfx;

import javafx.fxml.FXML;


import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.util.StringConverter;
import org.example.Density;
import org.example.FileGameOfLifeBoardDao;
import org.example.GameOfLifeBoard;
import org.example.PlainGameOfLifeSimulator;
import org.example.AuthorsResource;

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
    public Label width_label;
    @FXML
    public Label height_label;
    @FXML
    public Label density_label;
    @FXML
    public Button load;
    @FXML
    public Button simulate;
    @FXML
    private ComboBox<String>languageSelector;
    @FXML
    private Label author1Label;
    @FXML
    private Label author2Label;

    private GameOfLifeBoard board;
    private ResourceBundle authorsResources;

    /**
     * @param url
     * @param resourceBundle
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        density.setConverter(new StringConverter<>() {
            @Override
            public String toString(Density density) {
                return translateDensity(density);
            }

            @Override
            public Density fromString(String s) {
                for(Density d : Density.values()) {
                    if(translateDensity(d).equals(s)) {
                        return d;
                    }
                }
                return null;
            }
        });
        density.getItems().addAll(Density.values());
        density.setValue(Density.MEDIUM);
        languageSelector.getItems().addAll("English", "Polski", "Deutsch");
        languageSelector.setValue("English");
        languageSelector.setOnAction(event -> changeLanguage());
        reloadText();

        authorsResources = new AuthorsResource();
        author1Label.setText(authorsResources.getString("author1"));
        author2Label.setText(authorsResources.getString("author2"));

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
        ResourceBundle resourceBundle = LanguageSelector.getResourceBundle("ConfigForm");
        width.setPromptText(resourceBundle.getString("width_prompt"));
        height.setPromptText(resourceBundle.getString("height_prompt"));
        simulate.setText(resourceBundle.getString("simulate_button"));
        load.setText(resourceBundle.getString("load"));
        width_label.setText(resourceBundle.getString("width_label"));
        height_label.setText(resourceBundle.getString("height_label"));
        density_label.setText(resourceBundle.getString("density_label"));
        density.setItems(density.getItems());
    }

    public static String translateDensity(Density density) {
        ResourceBundle resourceBundle = LanguageSelector.getResourceBundle("ConfigForm");
        switch (density){
            case LOW: return resourceBundle.getString("density.LOW");
            case MEDIUM: return resourceBundle.getString("density.MEDIUM");
            case HIGH: return resourceBundle.getString("density.HIGH");
        }
        return density.name();
    }

    private void showErrorPopup(){
        ResourceBundle resourceBundle = LanguageSelector.getResourceBundle("ConfigForm");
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

        try (FileGameOfLifeBoardDao dao = new FileGameOfLifeBoardDao(file.toString())) {
            Navigator.switchPage(BoardDisplayController.class, getStage(), dao.read());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void onSimulationPressed() {
        try{
            int widthValue = Integer.parseInt(width.getText());
            int heightValue = Integer.parseInt(height.getText());
            if(widthValue < 4 || widthValue > 20  || heightValue < 4 || heightValue > 20) {
                showErrorPopup();
                return;
            }
        }
        catch(NumberFormatException e){
            showErrorPopup();
            return;
        }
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
