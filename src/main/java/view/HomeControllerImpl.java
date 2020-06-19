package view;

import java.io.IOException;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import controller.SudokuGameHandler;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import utilities.Difficulty;
import utilities.Scenes;

public class HomeControllerImpl implements SceneController, HomeController {

    @FXML
    private AnchorPane root;

    @FXML
    private ComboBox<Difficulty> cmbBox;

    @FXML
    private Button newGameBtn;

    @FXML
    private Button resumeGameBtn;

    @FXML
    private ImageView homeImage;

    @FXML
    private Button settingsBtn;

    private View view;
    private SudokuGameHandler handler;
    //private String selectedDifficulty;
    //private boolean resumeGameIsPresent;
    private ObservableList<Difficulty> options = FXCollections.observableArrayList(Stream.of(Difficulty.values())
                                                                                     //.map(e -> e.toString())
                                                                                     .collect(Collectors.toList()));

    @FXML
    private void initialize() {
        cmbBox.setItems(options);
    }

    @FXML
    public final void newGameBtn() throws IOException {
       if (cmbBox.getSelectionModel().isEmpty()) {
            final Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("Choose difficulty");
            alert.showAndWait();
        } else {
            handler.newGame(cmbBox.getSelectionModel().getSelectedItem());
            view.setScene(Scenes.GAME);
        }
    }


    @FXML
    public final void resumeGameBtn() throws IOException {
        handler.resumeGame();
        view.setScene(Scenes.GAME);
    }

    @FXML
    public final void settingsBtn() throws IOException {
        view.setScene(Scenes.SETTINGS);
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
        //this.handler = handler;
    }

    @Override
    public final void setResumeBtn() {
        resumeGameBtn.setDisable(!handler.previousGameExist());
    }
}
