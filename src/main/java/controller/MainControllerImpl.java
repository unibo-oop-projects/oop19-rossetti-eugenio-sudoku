package controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import model.SudokuLogic;
import model.SudokuLogicImpl;
import utility.Difficulty;

public class MainControllerImpl implements MainController {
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
    private final String gridPath = "src" + SEPARATOR + "main" + SEPARATOR + "resources" + SEPARATOR;
    private final Random rand = new Random();
    private SudokuLogic model;
    private Settings settings;

    public MainControllerImpl() {
        setSettings();
    }

    @Override
    public void newGame(final Difficulty diff) throws IOException {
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
        } catch (ClassNotFoundException | IOException e) {
            e.printStackTrace();
        }


    }

    @Override
    public void saveGame() throws IOException {
        final File file = new File(SAVE_PATH);
        saveFile(file, model);
        //saveSettings(); salvare al cambio delle impostazioni
    }

    @Override
    public boolean previousFileExist(final String path) {
        final File file = new File(path);
        return file.exists();
    }

    private void setSettings() {
        if (previousFileExist(SETTINGS_PATH)) {
            final File file = new File(SAVE_PATH);
            try (
                    ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(file))
                  ) {
                      final Settings userSettings = (Settings) inputStream.readObject();
                      settings = userSettings;
                  } catch (ClassNotFoundException | IOException e) {
                      e.printStackTrace();
                  }
        } else {
            settings = new SettingsImpl();
        }
    }

    private void saveSettings() {
        final File file = new File(SETTINGS_PATH);
        saveFile(file, settings);
    }

    private void saveFile(final File file, final Object obj) {
        file.getParentFile().mkdirs();
        try (
          ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(file))
        ) {
            outputStream.writeObject(obj);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String selectPath(final Difficulty diff, final String path) {
        return path + diff.toString();
    }

    private List<String> loadFromFile(final String path) throws IOException {
        return new ArrayList<String>(Files.lines(Paths.get(path)).collect(Collectors.toList()));
    }

    private String[] selectSudoku(final List<String> list) {
        return list.get(rand.nextInt(list.size() - 1)).split(SUDOKU_SEPARATOR);
    }
}
