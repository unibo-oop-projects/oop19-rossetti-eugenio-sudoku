package view;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import com.google.common.base.Optional;
import java.util.List;
import controller.Settings;
import controller.SudokuGameHandler;
import javafx.css.PseudoClass;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.util.Pair;
import model.SudokuLogic;
import utilities.Scenes;

public class GameControllerImpl implements SceneController {

    private static final String EMPTY_CELL = "";
    private static final String EMPTY = "0";
    private static final String INITIAL = "initial";
    private static final String NOT_INITIAL = "notInitial";
    private static final int FIRST_LINE = 2;
    private static final int SECOND_LINE = 5;
    private final PseudoClass right = PseudoClass.getPseudoClass("right");
    private final PseudoClass bottom = PseudoClass.getPseudoClass("bottom");
    private final PseudoClass error = PseudoClass.getPseudoClass("error");
    private final PseudoClass highlight = PseudoClass.getPseudoClass("highlight");
    private final PseudoClass samevalue = PseudoClass.getPseudoClass("samevalue");
    private Button delete;
    private TextField selectedTextField; 
    private List<TextField> textFieldList;
    private Map<TextField, Pair<Integer, Integer>> positionGrid;
    private View view;
    private SudokuGameHandler handler;
    private SudokuLogic logic;
    private Settings settings;

    @FXML
    private GridPane sudokuGrid;

    @FXML
    private HBox buttonsBox; 

    @FXML
    public final void exitBtn() throws IOException {
        final Alert alert = new Alert(AlertType.CONFIRMATION, "Are you sure you want to quit? All progress will be saved.", ButtonType.YES, ButtonType.CANCEL);
        alert.showAndWait();
        if (alert.getResult() == ButtonType.YES) {
            this.handler.saveGame();
            this.view.setScene(Scenes.HOME);
        }
    }

    @FXML
    private void initialize() {
        this.delete = new Button();
        this.delete.setId("deleteBtn");
        this.buttonsBox.getChildren().add(delete);
    }

    /**
     * 
     */
    private void buildGrid() {
        this.textFieldList = new ArrayList<>();
        this.positionGrid = new HashMap<>();
        this.setDeleteButton();
        this.setTextFields();
        this.viewUpdate();
    }

    /**
     * 
     * @param s
     * @return
     */
    private String checkStringValue(final String s) {
        if (s.equals(EMPTY)) {
            return EMPTY_CELL;
        }
        return s;
    }

    /**
     * 
     */
    private void viewUpdate() {
            final Map<Pair<Integer, Integer>, Pair<Optional<Integer>, Boolean>> map = logic.getValues();
            final List<Pair<Optional<Integer>, Boolean>> list = map.entrySet()
                                                                   .stream()
                                                                   .map(e -> e.getValue())
                                                                   .collect(Collectors.toList());
            for (int i = 0; i < list.size(); i++) {
                this.textFieldList.get(i).setText(checkStringValue(String.valueOf(list.get(i).getKey().or(0))));
                if (this.settings.assistsOn()) {
                    this.showErrors(textFieldList.get(i), list.get(i).getValue());
                    this.highlightSameDigits(textFieldList.get(i));
                }
            }
            if (this.logic.isDone()) {
                final Alert alert = new Alert(AlertType.CONFIRMATION, "You WON!", ButtonType.OK);
                alert.showAndWait();
                this.view.setScene(Scenes.HOME);
            }
    }

    /**
     * 
     * @param field
     * @param value
     */
    private void showErrors(final TextField field, final boolean value) {
        field.pseudoClassStateChanged(error, !value);
    }

    /**
     * 
     * @param field
     */
    private void highlightSameDigits(final TextField field) {
        if (this.selectedTextField != null) {
            if (!this.selectedTextField.getText().isBlank() && field.getText().equals(this.selectedTextField.getText())) {
                field.pseudoClassStateChanged(samevalue, true);
                } else {
                    field.pseudoClassStateChanged(samevalue, false);
            }
        }
    }

    /**
     * 
     * @param value
     */
    private void setInputButtons(final int value) {
        final Button numBtn = new Button(String.valueOf(value + 1));
        this.buttonsBox.getChildren().add(numBtn);
        numBtn.setOnAction(e -> {
            if (this.selectedTextField != null && this.selectedTextField.getText().isBlank()) {
                final Button bt = (Button) e.getSource();
                if (!bt.getText().equals(this.selectedTextField.getText())) {
                    final Pair<Integer, Integer> pair = this.positionGrid.get(this.selectedTextField);
                    this.logic.hit(pair.getKey(), pair.getValue(), Integer.parseInt(bt.getText().isBlank() ? EMPTY : bt.getText()));
                    this.selectedTextField = null;
                    this.deselectPseudoClass(highlight);
                    this.viewUpdate();
                }
            }
        });
    }

    /**
     * 
     */
    private void setTextFields() {
        final String[] initialgrid = logic.getInitialGrid();
        int i = 0;
        for (int r = 0; r <  this.logic.getSize(); r++) {
            for (int c = 0; c < this.logic.getSize(); c++) {
                final TextField field = new TextField();
                field.setText(this.checkStringValue(initialgrid[i]));
                i++;
                field.setEditable(false); 
                field.setCursor(Cursor.DEFAULT);
                field.setId(field.getText().isBlank() ? NOT_INITIAL : INITIAL);
                field.pseudoClassStateChanged(error, false);
                field.pseudoClassStateChanged(highlight, false);
                field.pseudoClassStateChanged(samevalue, false);
                field.pseudoClassStateChanged(right, c > FIRST_LINE && c <= SECOND_LINE && (r <= FIRST_LINE || r > SECOND_LINE));
                field.pseudoClassStateChanged(bottom, r > FIRST_LINE && r <= SECOND_LINE && (c <= FIRST_LINE || c > SECOND_LINE));
                field.setOnMouseClicked(new EventHandler<Event>() {

                    @Override
                    public void handle(final Event e) {
                        selectedTextField = (TextField) e.getSource();
                        if (settings.assistsOn()) {
                            if (selectedTextField.getId().equals("notInitial")) {
                                allHighlights(selectedTextField);
                            } else {
                                deselectPseudoClass(highlight);
                            }
                            viewUpdate();
                        }
                    }
                });
                this.textFieldList.add(field);
                this.positionGrid.put(field, new Pair<Integer, Integer>(r, c));
                this.sudokuGrid.add(field, c, r);
            }
            this.setInputButtons(r);
        }
    }

    /**
     * 
     */
    private void setDeleteButton() {
        this.delete.setOnAction(e -> {
            if (selectedTextField != null) {
                final Pair<Integer, Integer> pair = this.positionGrid.get(selectedTextField);
                this.logic.remove(pair.getKey(), pair.getValue());
                this.selectedTextField = null;
                this.deselectPseudoClass(highlight);
                this.deselectPseudoClass(samevalue);
                this.viewUpdate();
            }
        });
    }
    /**
     * 
     * @param text
     */
    private void allHighlights(final TextField text) {
        this.deselectPseudoClass(highlight);
        final int row = this.positionGrid.get(text).getKey();
        final int col = this.positionGrid.get(text).getValue();
        this.highlightSameRow(row);
        this.highlightSameColumn(col);
        this.highlightSameSquare(row, col);
    }

    private void deselectPseudoClass(final PseudoClass name) {
        this.textFieldList.forEach(elem -> elem.pseudoClassStateChanged(name, false));
    }
    /**
     * 
     * @param row
     */
    private void highlightSameRow(final int row) {
        this.positionGrid.entrySet()
                         .stream()
                         .filter(e -> e.getValue().getKey().equals(row))
                         .map(e -> e.getKey())
                         .collect(Collectors.toList())
                         .forEach(elem -> elem.pseudoClassStateChanged(highlight, true));
    }

    /**
     * 
     * @param col
     */
    private void highlightSameColumn(final int col) {
        this.positionGrid.entrySet()
                         .stream()
                         .filter(e -> e.getValue().getValue().equals(col))
                         .map(e -> e.getKey())
                         .collect(Collectors.toList()) 
                         .forEach(elem -> elem.pseudoClassStateChanged(highlight, true));
    }

    /**
     * 
     * @param row
     * @param col
     */
    private void highlightSameSquare(final int row, final int col) {
        final int subRow = row - row % logic.getSquareSize();
        final int subCol = col - col % logic.getSquareSize();
        this.positionGrid.entrySet()
                         .stream()
                         .filter(r -> r.getValue().getKey() >= subRow && r.getValue().getKey() < (subRow + logic.getSquareSize()))
                         .filter(c -> c.getValue().getValue() >= subCol && c.getValue().getValue() < (subCol + logic.getSquareSize()))
                         .map(e -> e.getKey())
                         .collect(Collectors.toList())
                         .forEach(elem -> elem.pseudoClassStateChanged(highlight, true));
    }

    @Override
    public final void setSudokuGameHandler(final SudokuGameHandler handler) {
        this.handler = handler;
        this.logic = handler.getLogic();
        this.settings = handler.getSettings();
        this.buildGrid();
    }

    @Override
    public final void setView(final View view) {
        this.view = view;
    }
}
