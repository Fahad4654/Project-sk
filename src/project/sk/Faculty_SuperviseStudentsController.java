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
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class Faculty_SuperviseStudentsController implements Initializable {

    @FXML
    private AnchorPane textArea;
    @FXML
    private TextArea studentInfoTextArea;
    @FXML
    private Button SubmitButton;
    @FXML
    private TextArea superviseStudentsSuggestionTextArea;
    @FXML
    private RadioButton superviseStudentsRadioButton1;
    @FXML
    private RadioButton superviseStudentsRadioButton2;
    @FXML
    private Button previousButton;
    @FXML
    private Button logoutButton;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
