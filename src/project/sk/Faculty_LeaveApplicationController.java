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
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class Faculty_LeaveApplicationController implements Initializable {

    @FXML
    private AnchorPane textArea;
    @FXML
    private TextArea apllicationTextArea;
    @FXML
    private Button applicationSubmitButton;
    @FXML
    private DatePicker applicationFromDatePicker;
    @FXML
    private DatePicker applicationToDatePicker;
    @FXML
    private Button logoutButton;
    @FXML
    private Button previousButton;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
