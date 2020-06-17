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

public class MainControllerImpl implements MainController{
    private static final int SUDOKU_SIZE = 9;
    private static final int SUDOKU_SQUARE_SIZE = 3;  
    private static final int INITIAL_LINE = 0;
    private static final int SOLUTION_LINE = 1;
    private static final String SUDOKU_SEPARATOR = ",";
    private static final String FORMAT = ".txt";
    private static final String SAVE_FORMAT = ".obj";
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String SAVE_PATH = System.getProperty("user.home") + SEPARATOR + ".SuDoKu" + SEPARATOR + "GameData" + SAVE_FORMAT;
    private final String gridPath = "src" + SEPARATOR + "main" + SEPARATOR + "resources" + SEPARATOR;
    private Random rand = new Random();
    private SudokuLogic model;

    public MainControllerImpl() {
        // TODO Auto-generated constructor stub
    }

    @Override
    public void newGame(final Difficulty diff) throws IOException{
        String[] selected = selectSudoku(loadFromFile(selectPath(diff, gridPath).concat(FORMAT)));
        int[] i1 = Stream.of(selected[INITIAL_LINE].split("")).mapToInt(Integer::parseInt).toArray();
        int[] i2 = Stream.of(selected[SOLUTION_LINE].split("")).mapToInt(Integer::parseInt).toArray(); 
        model = new SudokuLogicImpl(i1, i2, SUDOKU_SIZE, SUDOKU_SQUARE_SIZE);
    }

    @Override
    public final void resumeGame() throws IOException{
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
    public void saveGame() throws IOException{
        final File file = new File(SAVE_PATH);
        file.getParentFile().mkdirs();
        try (
          ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(file))
        ) {
            outputStream.writeObject(model);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean previousGameExist() {
        final File file = new File(SAVE_PATH);
        if (file.exists()) {
            return true;
        }
        return false;
    }

    private String selectPath(final Difficulty diff, final String path) {
        return path + diff.toString();
    }

    private List<String> loadFromFile(String path) throws IOException {
        return new ArrayList<String>(Files.lines(Paths.get(path)).collect(Collectors.toList()));  
    }

    private String[] selectSudoku(final List<String> list) {
        return list.get(rand.nextInt(list.size() - 1)).split(SUDOKU_SEPARATOR);
    }
}
