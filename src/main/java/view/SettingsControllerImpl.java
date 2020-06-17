package view;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class SettingsControllerImpl implements SettingsController{

    @FXML
    private Label darkThemeLabel;

    @FXML
    private Label assistsLabel;

    @FXML
    private Button exitBtn;

    @FXML
    private AnchorPane root;

    @FXML
    private ToggleButton darkThemeBtn;

    @FXML
    private ToggleButton assistsBtn;

    /*
    @FXML
    void exitBtn(ActionEvent event) {

    }
    */

    
    @FXML
    @Override
    public void exitBtn() throws IOException {
        final Parent pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/HomeController.fxml"));
        final Stage stage = (Stage) this.root.getScene().getWindow();
        final Scene scene = new Scene(pane, stage.getScene().getWidth(), stage.getScene().getHeight());
        scene.getStylesheets().add(ClassLoader.getSystemResource("css/" + "light_theme_home.css").toExternalForm());
        stage.setScene(scene);
        stage.show();
    }
}
