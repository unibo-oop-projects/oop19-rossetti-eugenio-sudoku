package view;

import java.io.IOException;

import controller.Settings;
import controller.SudokuGameHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import utilities.Scenes;

public class ViewImpl implements View {

    private static final String TITLE = "SuDoKu";
    private final Stage stage;
    private final SudokuGameHandler gameHandler;
    private final Settings actualSettings;

    public ViewImpl(final Stage stage, final SudokuGameHandler gameHandler) {
        this.stage = stage;
        this.gameHandler = gameHandler;
        this.actualSettings = gameHandler.getSettings();
    }
 
    public final void init() {
        setScene(Scenes.HOME);
        stage.getIcons().add(new Image(ClassLoader.getSystemResource("images/light/sudoku_icon.png").toExternalForm()));
        stage.show();
        stage.setMinWidth(stage.getWidth());
        stage.setMinHeight(stage.getHeight());
    }

    public final void setScene(final Scenes scene) {
        try {
            final FXMLLoader root = scene.getLoader();
            final Scene newScene = new Scene(root.load());
            final SceneController controller = root.getController();
            controller.setSudokuGameHandler(gameHandler);
            controller.setView(this);
            stage.setTitle(TITLE);
            newScene.getStylesheets().add(ClassLoader.getSystemResource(actualSettings.getTheme().getCss(scene)).toExternalForm());
            stage.setScene(newScene);
            stage.show();
            stage.setMinWidth(stage.getWidth());
            stage.setMinHeight(stage.getHeight());
        } catch (IOException e) {
            e.getStackTrace();
        }
    }

    public final Stage getStage() {
        return stage;
    }
}
