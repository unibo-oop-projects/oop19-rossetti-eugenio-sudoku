package model;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import javafx.util.Pair;

public class SudokuLogicImpl implements SudokuLogic{

    private final int size;
    private final int squareSize;
    private static final int EMPTY_VALUE = 0;
    private int[][] solution;
    private Map<Pair<Integer, Integer>, Optional<Integer>> initialGrid;
    private Map<Pair<Integer, Integer>, Pair<Optional<Integer>, Boolean>> sudokuGrid;
    
    Comparator<Pair<Integer, Integer>> pairComparator = new Comparator<Pair<Integer, Integer>>() {
        @Override public int compare(Pair<Integer, Integer> p1, Pair<Integer,Integer> p2) {
            return p1.getKey() == (p2.getKey()) ? p1.getValue().compareTo(p2.getValue()) : p1.getKey().compareTo(p2.getKey());
        }           
    };
    
    public SudokuLogicImpl(final String[] initialGrid, final String[] currentGrid, final String[] solution, final int size, final int squareSize) {
        this.sudokuGrid = new TreeMap<>(pairComparator);
        this.initialGrid = new TreeMap<>(pairComparator);
        this.solution = new int[size][size];
        this.size = size;
        this.squareSize = squareSize;
        //this.solution = Arrays.stream(solution).mapToInt(Integer::valueOf).toArray();
        int c = 0;
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                this.initialGrid.put(new Pair<>(i, j), Integer.valueOf(initialGrid[c]) == EMPTY_VALUE ? Optional.empty() : Optional.of(Integer.valueOf(initialGrid[c])));
                this.sudokuGrid.put(new Pair<>(i, j), Integer.valueOf(currentGrid[c]) == EMPTY_VALUE ? new Pair<>(Optional.empty(), false) : new Pair<>(Optional.of(Integer.valueOf(currentGrid[c])), true));
                this.solution[i][j] = Integer.valueOf(solution[c]);
                c++;
            }
        } 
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


