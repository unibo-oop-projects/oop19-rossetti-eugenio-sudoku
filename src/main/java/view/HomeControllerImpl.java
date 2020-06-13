package view;

import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class HomeControllerImpl implements HomeController {
    
    @FXML
    private ComboBox<String> cmbBox;
        
    @FXML
    private Label difficultyLabel;
    ObservableList<String> options = FXCollections.observableArrayList("Easy","Medium","Difficult");
    /*
    private void setScene(final Parent pane) {
        
    }
    */

    @FXML
    private void initialize() {      
        cmbBox.setItems(options);
    }

    @FXML
    @Override
    public void newGameBtn() {
        // TODO Auto-generated method stub
        
    }

    @FXML
    @Override
    public void resumeGameBtn() {
        // TODO Auto-generated method stub
        
    }

    @FXML
    @Override
    public void settingsBtn() {
        // TODO Auto-generated method stub
        
    }

}
