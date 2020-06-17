package controller;

import java.io.IOException;

import utility.Difficulty;

public interface MainController {
    
    void newGame(Difficulty diff) throws IOException;
    
    void resumeGame() throws IOException;
    
    void saveGame() throws IOException;
    
    boolean previousGameExist();
    
}
