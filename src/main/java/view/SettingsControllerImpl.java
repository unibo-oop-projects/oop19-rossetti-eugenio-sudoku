package view;

import controller.Settings;
import controller.SudokuGameHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.AnchorPane;
import utilities.Scenes;

public class SettingsControllerImpl implements SceneController {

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

    private View view;
    private SudokuGameHandler handler; 
    private Settings settings;

    @FXML
    public final void darkThemeBtnOnClick() {
        if (darkThemeBtn.isSelected()) {
            darkThemeBtn.setText("ON");
            settings.setDarkTheme();
        } else {
            darkThemeBtn.setText("OFF");
            settings.setDarkTheme();
        }
        view.setScene(Scenes.SETTINGS);
    }

    @FXML
    public final void assistsBtnOnClick() {
        if (assistsBtn.isSelected()) {
            assistsBtn.setText("ON");
            settings.setAssists();
        } else {
            assistsBtn.setText("OFF");
            settings.setAssists();
        }
    }

    @FXML
    public final void exitBtn() {
        view.setScene(Scenes.HOME);
    }

    @Override
    public final void setSudokuGameHandler(final SudokuGameHandler handler) {
        this.handler = handler;
    }

    @Override
        public final void setView(final View view) {
           this.view = view;
    }

    @Override
    public final void setSettings() {
        this.settings = this.handler.getSettings();
        darkThemeBtn.setSelected(settings.isDarkThemeOn());
        darkThemeBtn.setText(darkThemeBtn.isSelected() ? "ON" : "OFF");
        assistsBtn.setSelected(settings.isAssistsOn());
        assistsBtn.setText(assistsBtn.isSelected() ? "ON" : "OFF");
    }
}
