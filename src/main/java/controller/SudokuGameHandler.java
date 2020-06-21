package controller;

import java.io.IOException;
import java.net.URISyntaxException;

import model.SudokuLogic;
import utilities.Difficulty;

public interface SudokuGameHandler {

    /**
     * Start a new game.
     * @param diff Difficulty of the game
     * @throws IOException
     * @throws URISyntaxException 
     */
    void newGame(Difficulty diff) throws IOException;

    /**
     * Restart a previous game.
     * @throws IOException
     */
    void resumeGame() throws IOException;

    /**
     * Save the actual game.
     * @throws IOException
     */
    void saveGame() throws IOException;

    /**
     * Check if previouse game exist.
     * @return if exist 
     */
    boolean previousGameExist();

    /**
     * 
     * @return currentSettings
     */
    Settings getSettings();

    /**
     * 
     * @return
     */
    SudokuLogic getLogic();

    /*
    int getSize();
    int getSquareSize();
    int[] getInitialGrid();
    void setValue(int x, int y, int value);
    */
}
