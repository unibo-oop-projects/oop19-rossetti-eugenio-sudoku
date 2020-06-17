package view;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import utility.Difficulty;

public class HomeControllerImpl implements HomeController {
    
    @FXML
    private AnchorPane root;
    
    @FXML
    private ComboBox<String> cmbBox;
    
    private String selectedDifficulty;
    ObservableList<String> options = FXCollections.observableArrayList(Stream.of(Difficulty.values())
                                                                             .map(e -> e.toString())
                                                                             .collect(Collectors.toList()));

    @FXML
    private void initialize() {      
        cmbBox.setItems(options);
    }

    @FXML
    @Override
    public void newGameBtn() throws IOException {
        final Parent pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/GameController.fxml"));
        final Stage stage = (Stage) this.root.getScene().getWindow();
        final Scene scene = new Scene(pane, stage.getScene().getWidth(), stage.getScene().getHeight());
        scene.getStylesheets().add(ClassLoader.getSystemResource("css/" + "light_theme_game.css").toExternalForm());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    @Override
    public void resumeGameBtn() {
        // TODO Auto-generated method stub
        
    }

    @FXML
    @Override
    public void settingsBtn() throws IOException {
        final Parent pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/SettingsController.fxml"));
        final Stage stage = (Stage) this.root.getScene().getWindow();
        final Scene scene = new Scene(pane, stage.getScene().getWidth(), stage.getScene().getHeight());
        scene.getStylesheets().add(ClassLoader.getSystemResource("css/" + "light_theme_settings.css").toExternalForm());
        stage.setScene(scene);
        stage.show();
    }

}
