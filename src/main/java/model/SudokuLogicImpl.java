package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import javafx.util.Pair;
import com.google.common.base.Optional;

public class SudokuLogicImpl implements SudokuLogic, Serializable {

    private static final long serialVersionUID = -304596429699396494L;
    private static final int EMPTY_VALUE = 0;
    private final int size;
    private final int squareSize;
    private final int[] solution;
    private Map<Pair<Integer, Integer>, Optional<Integer>> initialGrid;
    private Map<Pair<Integer, Integer>, Pair<Optional<Integer>, Boolean>> sudokuGrid;
    /**
     * Setup the Sudoku.
     * @param initialGrid Initial grid
     * @param solution Solution of Sudoku
     * @param size Size of Sudoku
     * @param squareSize SquareSize of Sudoku
     */
    public SudokuLogicImpl(final int[] initialGrid, final int[] solution, final int size, final int squareSize) {
        this.sudokuGrid = new TreeMap<>(new PairComparator());
        this.initialGrid = new TreeMap<>(new PairComparator());
        this.size = size;
        this.squareSize = squareSize;
        this.solution = solution;
        int c = 0;
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                this.initialGrid.put(new Pair<>(i, j), initialGrid[c] == EMPTY_VALUE ? Optional.absent() : Optional.of(initialGrid[c]));
                this.sudokuGrid.put(new Pair<>(i, j), initialGrid[c] == EMPTY_VALUE ? new Pair<>(Optional.absent(), false) : new Pair<>(Optional.of(initialGrid[c]), true));
                c++;
            }
        }
    }

    @Override
    public final void hit(final int x, final int y, final int value) {
        Pair<Integer, Integer> p = new Pair<>(x, y);
        if (!initialGrid.get(p).isPresent()) {
            sudokuGrid.put(p, new Pair<>(Optional.of(value), checkRow(x, value) && checkColumn(y, value) && checkSquare(x, y, value)));
        }

    }

    @Override
    public final void remove(final int x, final int y) {
        if (!initialGrid.get(new Pair<>(x, y)).isPresent()) {
            sudokuGrid.put(new Pair<>(x, y), new Pair<>(Optional.absent(), false));
        }
    }

    /**
     * Check if element is unique in row.
     * @param x Row of the element
     * @param value Value of the element
     * @return if value is unique in row
     */
    private boolean checkRow(final int x, final int value) {
        List<Pair<Integer,Integer>> list = sudokuGrid.entrySet()
                                                      .stream()
                                                      .filter(r -> r.getKey().getKey().equals(x))
                                                      .filter(m -> m.getValue().getKey().isPresent())
                                                      .filter(m -> m.getValue().getKey().get().equals(value))
                                                      .map(i -> i.getKey())
                                                      .collect(Collectors.toList());
        return !sudokuGrid.entrySet()
                         .stream()
                         .filter(r -> r.getKey().getKey().equals(x))
                         .filter(m -> m.getValue().getKey().isPresent())
                         .anyMatch(m -> m.getValue().getKey().get().equals(value));
    }

    /**
     * Check if element is unique in column.
     * @param y Column of the element
     * @param value Value of the element
     * @return if value is unique in column
     */
    private boolean checkColumn(final int y, final int value) {
        return !sudokuGrid.entrySet()
                         .stream()
                         .filter(c -> c.getKey().getValue().equals(y))
                         .filter(m -> m.getValue().getKey().isPresent())
                         .anyMatch(m -> m.getValue().getKey().get().equals(value));
    }

    /**
     * Check if element is unique in square.
     * @param x Row of the element
     * @param y Column of the element
     * @param value Value of the element
     * @return if value is unique in square
     */
    private boolean checkSquare(final int x, final int y, final int value) {
        int subX = x - x % squareSize;
        int subY = y - y % squareSize;
        return !sudokuGrid.entrySet()
                         .stream()
                         .filter(r -> r.getKey().getKey() >= subX && r.getKey().getKey() < (subX + squareSize))
                         .filter(c -> c.getKey().getValue() >= subY && c.getKey().getValue() < (subY + squareSize))
                         .filter(m -> m.getValue().getKey().isPresent())
                         .anyMatch(m -> m.getValue().getKey().get() == value);
    }

    @Override
    public final boolean isDone() {
        return sudokuGrid.entrySet()
                         .stream()
                         .map(e -> e.getValue().getValue())
                         .allMatch(b -> b.equals(true));
    }

    @Override
    public final Map<Pair<Integer, Integer>, Pair<Optional<Integer>, Boolean>> getValues() {
        return Collections.unmodifiableMap(sudokuGrid);
    }

    @Override
    public final String[] getSolution() {
        return Arrays.stream(solution).mapToObj(Integer::toString).toArray(String[]::new);
    }

    @Override
    public final int[] getSudokuGrid() {
        return sudokuGrid.entrySet().stream().map(i -> i.getValue().getKey().or(EMPTY_VALUE)).mapToInt(x -> x).toArray();
    }
    /*
    @Override
    public final Pair<String, Boolean> getCell(final Pair<Integer, Integer> pos) {
        //return sudokuGrid.get(pos);
        //return new Pair<Optional<Integer>, Boolean>(initialGrid.get(pos), true);
        System.out.print(sudokuGrid.entrySet().stream().map(i -> i.getValue().getKey().or(EMPTY_VALUE)).map(String::valueOf).collect(Collectors.toList()));
        System.out.println(pos.toString());
        System.out.println(sudokuGrid.get(new Pair<>(pos.getKey(), pos.getValue())).getKey().toString());
        return new Pair<String, Boolean>(sudokuGrid.get(pos).getKey().or(EMPTY_VALUE).toString(), true);
    }
     */
    @Override
    public final String[] getInitialGrid() {
        return initialGrid.entrySet().stream().map(i -> i.getValue().or(EMPTY_VALUE)).map(String::valueOf).toArray(String[]::new);
    }

    @Override
    public final int getSize() {
        return size;
    }

    @Override
    public final int getSquareSize() {
        return squareSize;
    }

    /**
     * Custom comparator for TreeMap.
     */
    private static class PairComparator implements Comparator<Pair<Integer, Integer>>, Serializable {

            private static final long serialVersionUID = -1134203414355055727L;

            @Override 
            public int compare(final Pair<Integer, Integer> p1, final Pair<Integer, Integer> p2) {
                return p1.getKey().equals(p2.getKey()) ? p1.getValue().compareTo(p2.getValue()) : p1.getKey().compareTo(p2.getKey());
            }
    };
}


