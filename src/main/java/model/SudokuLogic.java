package model;

import java.util.Map;
import java.util.Optional;

import javafx.util.Pair;

/**
 * The Sudoku game model.
 *
 */
public interface SudokuLogic {

    void hit(int x,int y, int value);
    
    void remove(int x, int y);
    
    boolean isDone();
    
    Map<Pair<Integer, Integer>, Pair<Optional<Integer>, Boolean>> getValues();
}
