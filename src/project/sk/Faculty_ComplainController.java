/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project.sk;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class Faculty_ComplainController implements Initializable {

    @FXML
    private AnchorPane textArea;
    @FXML
    private TextArea Complaintextarea;
    @FXML
    private TextField complainID;
    @FXML
    private TextField complainReason;
    @FXML
    private Button complainSubmitButton;
    @FXML
    private Button logoutButton;
    @FXML
    private Button previousButton;
    @FXML
    private Button logoutButton1;
    @FXML
    private Button logoutButton2;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
