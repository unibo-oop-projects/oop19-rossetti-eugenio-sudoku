package view;

import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class GameControllerImpl implements GameController{
  
    private static final int N_CELL = 9;
    private Button delete = new Button();
    private final PseudoClass right = PseudoClass.getPseudoClass("right");
    private final PseudoClass bottom = PseudoClass.getPseudoClass("bottom");
    
    @FXML
    private GridPane sudokuGrid = new GridPane();
    
    @FXML
    private HBox buttonsBox = new HBox();
    
    private TextField[][] fields = new TextField[9][9];

    @Override
    public void exitBtn() {
        // TODO Auto-generated method stub
        
    }
    
    @FXML
    private void initialize() {
        for (int r = 0; r <  N_CELL; r++) {
            Button bt = new Button(String.valueOf(r+1));
            buttonsBox.getChildren().add(bt);
            for (int c = 0; c < N_CELL; c++) {
                TextField txt = new TextField();
                txt.setText(String.valueOf(r));
                txt.setEditable(false); 
                txt.setCursor(Cursor.DEFAULT);
                txt.pseudoClassStateChanged(right, c > 2 && c <= 5 && (r <= 2 || r > 5));
                txt.pseudoClassStateChanged(bottom, r > 2 && r <= 5 && (c <= 2 || c > 5));
                fields[r][c] = txt;
                sudokuGrid.add(txt, r, c);

            }
        }
        delete.setId("deleteBtn");
        buttonsBox.getChildren().add(delete);
        buttonsBox.setSpacing(5);
        buttonsBox.setAlignment(Pos.CENTER);
        fields[5][2].setText("");
    }
}
