package application;

import controller.SudokuGameHandler;
import controller.SudokuGameHandlerImpl;
import javafx.application.Application;
import javafx.stage.Stage;
import view.View;
import view.ViewImpl;

/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {

    @Override
    public void start(final Stage stage) throws Exception {

        /*
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/HomeController.fxml"));
        final Scene scene = new Scene(root);
         Stage configuration
        stage.setTitle("SuDoKu");
        scene.getStylesheets().add(ClassLoader.getSystemResource("css/" + "light_theme_home.css").toExternalForm());
        stage.setScene(scene);
        stage.show();
        stage.setMinWidth(stage.getWidth());
        stage.setMinHeight(stage.getHeight());
        */
        final SudokuGameHandler controller = new SudokuGameHandlerImpl();
        final View gui = new ViewImpl(stage, controller);
        gui.init();
    }

    /**
     * 
     * @param args unused
     */
    public static void main(final String[] args) {
        launch();
    }

}
