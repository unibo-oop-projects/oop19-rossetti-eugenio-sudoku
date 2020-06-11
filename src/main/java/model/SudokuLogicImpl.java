package model;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import javafx.util.Pair;

public class SudokuLogicImpl implements SudokuLogic{

    private final int size;
    private final int squareSize;
    private Map<Pair<Integer, Integer>, Optional<Integer>> initialGrid = new HashMap<>();
    private Map<Pair<Integer, Integer>, Pair<Optional<Integer>, Boolean>> sudokuGrid = new HashMap<>();   
    
    public SudokuLogicImpl(final int[][] grid, final int size, final int squareSize) {
        this.size = size;
        this.squareSize = squareSize;
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                sudokuGrid.put(new Pair<>(i, j), grid[i][j] == 0 ? new Pair<>(Optional.empty(), false) : new Pair<>(Optional.of(grid[i][j]), true));
            }
        }  
        initialGrid = sudokuGrid.entrySet().stream().collect(Collectors.toMap(k -> k.getKey(), v -> v.getValue().getKey()));
    }

    @Override
    public void hit(int x, int y, int value) {
        if (initialGrid.get(new Pair<>(x, y)).isEmpty()) {
            sudokuGrid.put(new Pair<>(x, y), new Pair<>(Optional.of(value), (checkRow(x,value) && checkColumn(y,value) && checkSquare(x,y,value))));
        }
        
    }
    
    @Override
    public void remove(int x, int y) {
        if (initialGrid.get(new Pair<>(x, y)).isEmpty()) {
            sudokuGrid.put(new Pair<>(x, y), new Pair<>(Optional.empty(),false));
        }
    }
    
    private boolean checkRow(int x, int value) {
        return !sudokuGrid.entrySet()
                         .stream()
                         .filter(r -> r.getKey().getKey().equals(x))
                         .anyMatch(m -> m.getValue().getKey().get().equals(value));                       
    }
    
    private boolean checkColumn(int y, int value) {
        return !sudokuGrid.entrySet()
                         .stream()
                         .filter(c -> c.getKey().getValue().equals(y))
                         .anyMatch(m -> m.getValue().getKey().get().equals(value));
    }
    
    private boolean checkSquare(int x, int y, int value) {
        int subX = x - x % squareSize;
        int subY = y - y % squareSize;
        return !sudokuGrid.entrySet()
                         .stream()
                         .filter(r -> r.getKey().getKey() >= subX && r.getKey().getKey() < (subX + squareSize))
                         .filter(c -> c.getKey().getKey() >= subY && c.getKey().getValue() < (subY + squareSize))
                         .anyMatch(m -> m.getValue().getKey().get().equals(value));
    }
     
    @Override
    public boolean isDone() {
        return sudokuGrid.entrySet()
                         .stream()
                         .map(e -> e.getValue().getValue())
                         .allMatch(b -> b.booleanValue() == true);
    }

    @Override
    public Map<Pair<Integer, Integer>, Pair<Optional<Integer>, Boolean>> getValues() {
        return Collections.unmodifiableMap(sudokuGrid);
    }
}


