package view;

import controller.Settings;
import controller.SudokuGameHandler;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

public class GameControllerImpl implements SceneController {

    private static final int N_CELL = 9;
    private static final String EMPTY_CELL = "";
    private static final int FIRST_LINE = 2;
    private static final int SECOND_LINE = 5;
    private Button delete = new Button();
    private final PseudoClass right = PseudoClass.getPseudoClass("right");
    private final PseudoClass bottom = PseudoClass.getPseudoClass("bottom");
    private TextField selectedTextField; 

    @FXML
    private GridPane sudokuGrid = new GridPane();

    @FXML
    private HBox buttonsBox = new HBox();

    private TextField[][] fields = new TextField[N_CELL][N_CELL];

    public void exitBtn() {
        // TODO Auto-generated method stub

    }

    @FXML
    private void initialize() {
        buildGrid();
        delete.setId("deleteBtn");
        buttonsBox.getChildren().add(delete);
        buttonsBox.setSpacing(5);
        buttonsBox.setAlignment(Pos.CENTER);
    }

    private void buildGrid() {
        for (int r = 0; r <  N_CELL; r++) {
            Button bt = new Button(String.valueOf(r + 1));
            buttonsBox.getChildren().add(bt);
            bt.setOnAction(e -> System.out.println(bt.getText()));
            for (int c = 0; c < N_CELL; c++) {
                TextField txt = new TextField();
                //txt.setText(String.valueOf(r));
                txt.setEditable(false); 
                txt.setCursor(Cursor.DEFAULT);
                txt.pseudoClassStateChanged(right, c > FIRST_LINE && c <= SECOND_LINE && (r <= FIRST_LINE || r > SECOND_LINE));
                txt.pseudoClassStateChanged(bottom, r > FIRST_LINE && r <= SECOND_LINE && (c <= FIRST_LINE || c > SECOND_LINE));
                fields[r][c] = txt;
                txt.setOnMouseClicked(e -> selectedTextField = txt);
                sudokuGrid.add(txt, r, c);

            }
        }
    }

    @Override
    public void setSudokuGameHandler(SudokuGameHandler handler) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void setView(View view) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void setSettings() {
        // TODO Auto-generated method stub
        
    }
}
