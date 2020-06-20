package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import model.SudokuLogic;
import model.SudokuLogicImpl;
import utilities.Difficulty;

public class SudokuGameHandlerImpl implements SudokuGameHandler {
    private static final int SUDOKU_SIZE = 9;
    private static final int SUDOKU_SQUARE_SIZE = 3;
    private static final int INITIAL_LINE = 0;
    private static final int SOLUTION_LINE = 1;
    private static final String SUDOKU_SEPARATOR = ",";
    private static final String FORMAT = ".txt";
    private static final String SAVE_FORMAT = ".obj";
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String SAVE_PATH = System.getProperty("user.home") + SEPARATOR + ".SuDoKu" + SEPARATOR + "GameData" + SAVE_FORMAT;
    private static final String SETTINGS_PATH = System.getProperty("user.home") + SEPARATOR + ".SuDoKu" + SEPARATOR + "SettingsData" + SAVE_FORMAT;
    private final String gridPath = "/sudokugrid/";
    private final Random rand = new Random();
    private SudokuLogic model;
    private Settings settings;

    /**
     * Setup the GameHandler.
     */
    public SudokuGameHandlerImpl() {
        resumeSettings();
    }

    @Override
    public final void newGame(final Difficulty diff) throws IOException {
        final String[] selected = selectSudoku(loadFromFile(selectPath(diff, gridPath).concat(FORMAT)));
        final int[] i1 = Stream.of(selected[INITIAL_LINE].split("")).mapToInt(Integer::parseInt).toArray();
        final int[] i2 = Stream.of(selected[SOLUTION_LINE].split("")).mapToInt(Integer::parseInt).toArray(); 
        model = new SudokuLogicImpl(i1, i2, SUDOKU_SIZE, SUDOKU_SQUARE_SIZE);
    }

    @Override
    public final void resumeGame() throws IOException {
        final File file = new File(SAVE_PATH);
        try (
          ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(file))
        ) {
            final SudokuLogic board = (SudokuLogic) inputStream.readObject();
            model = board;
            inputStream.close();
        } catch (ClassNotFoundException | IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public final void saveGame() throws IOException {
        final File file = new File(SAVE_PATH);
        saveFile(file, model);
    }

    @Override
    public final boolean previousGameExist() {
        return previousFileExist(SAVE_PATH);
    }

    /**
     * 
     * @param path
     * @return
     */
    private boolean previousFileExist(final String path) {
        final File file = new File(path);
        return file.exists();
    }

    /**
     * Setup the settings.
     */
    private void resumeSettings() {
        if (previousFileExist(SETTINGS_PATH)) {
            final File file = new File(SETTINGS_PATH);
            try (
              ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(file))
            ) {
                final Settings userSettings = (Settings) inputStream.readObject();
                settings = userSettings;
                inputStream.close();
            } catch (ClassNotFoundException | IOException e) {
                e.printStackTrace();
                  }
        } else {
            settings = new SettingsImpl();
        }
    }

    /**
     * Save the actual settings.
     * @throws IOException 
     */
    private void saveSettings() throws IOException {
        final File file = new File(SETTINGS_PATH);
        saveFile(file, settings);
    }

    /**
     * Save object in a certain file.
     * @param file File chosen
     * @param obj Object to save
     * @throws IOException 
     */
    private void saveFile(final File file, final Object obj) throws IOException {
        file.getParentFile().mkdirs();
        try (
          ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(file))
        ) {
            outputStream.writeObject(obj);
            outputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Concat difficulty name with chosen path.
     * @param diff Difficulty name to concat
     * @param path Path to concat
     * @return Final path
     */
    private String selectPath(final Difficulty diff, final String path) {
        return path + diff.toString().toLowerCase();
    }

    /**
     * Load all lines from a file.
     * @param path Path of the file
     * @return List of lines
     * @throws IOException
     * @throws URISyntaxException 
     */
    private List<String> loadFromFile(final String path) throws IOException {
        List<String> list = new ArrayList<String>();
        try (
          BufferedReader reader = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream(path)))
        ) {
            list = reader.lines().collect(Collectors.toList());
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
       return list;
    }

    /**
     * Select and split a random string of a list.
     * @param list List o
     * @return Splitted string into array 
     */
    private String[] selectSudoku(final List<String> list) {
        return list.get(rand.nextInt(list.size() - 1)).split(SUDOKU_SEPARATOR);
    }

    @Override
    public final Settings getSettings() {
        return this.settings;
    }

    @Override
    public final SudokuLogic getLogic() {
        return this.model;
    }
}
