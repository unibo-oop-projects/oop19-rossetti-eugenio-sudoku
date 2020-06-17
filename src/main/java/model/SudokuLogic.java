package model;

import java.util.Map;
import javafx.util.Pair;
import com.google.common.base.Optional;

/**
 * The Sudoku game model.
 *
 */
public interface SudokuLogic {

    void hit(int x, int y, int value);

    void remove(int x, int y);

    boolean isDone();

    Map<Pair<Integer, Integer>, Pair<Optional<Integer>, Boolean>> getValues();

    String[] getInitialGrid();

    String[] getSudokuGrid();

    String[] getSolution();

    int getSize();

    int getSquareSize();
}
