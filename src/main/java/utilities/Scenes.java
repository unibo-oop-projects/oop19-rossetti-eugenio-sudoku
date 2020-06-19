package utilities;

import java.io.IOException;

import javafx.fxml.FXMLLoader;

/**
 * 
 * Enumeration that defines scenes of the view.
 *
 */
public enum Scenes {
    /**
     * Home scene.
     */
    HOME("HomeController"),

    /**
     * Game scene.
     */
    GAME("GameController"),

    /**
     * Settings scene.
     */
    SETTINGS("SettingsController");

    private static final String PATH = "layouts/";
    private static final String FORMAT = ".fxml";
    private final String name;

    Scenes(final String name) {
        this.name = name;
    }

    public FXMLLoader getLoader() throws IOException {
        FXMLLoader root = new FXMLLoader(ClassLoader.getSystemResource(PATH + name + FORMAT));
        return root;
    }

    public String toString() {
        return this.name;
    }

}
