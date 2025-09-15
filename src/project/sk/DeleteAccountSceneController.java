/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project.sk;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class DeleteAccountSceneController implements Initializable {

    @FXML
    private TableView<?> TableView;
    @FXML
    private TableColumn<?, ?> IDCol;
    @FXML
    private TableColumn<?, ?> NameCol;
    @FXML
    private Button deleteAccountsButton;
    @FXML
    private Button backButton;
    @FXML
    private Button loadAccountsButton;
    @FXML
    private ComboBox<?> userTypeComboBox;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void deleteAccountsButtonOnClick(ActionEvent event) {
    }

    @FXML
    private void backButtonOnClick(ActionEvent event) {
    }

    @FXML
    private void loadAccountsButton(ActionEvent event) {
    }
    
}
