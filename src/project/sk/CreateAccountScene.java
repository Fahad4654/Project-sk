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
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class CreateAccountScene implements Initializable {

    @FXML
    private Button createAccountButton;
    @FXML
    private ComboBox<String> selectGenderComboBox;
    @FXML
    private DatePicker DateOfBirthDatePicker;
    @FXML
    private Button previousPageButton;
    @FXML
    private Button logoutButton;
    @FXML
    private TextField nameTextField;
    @FXML
    private TextField idTextField;
    @FXML
    private ComboBox<String> userTypeComboBox;
    @FXML
    private TextField contactTextField;
    @FXML
    private TextField AddressTextField;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        selectGenderComboBox.getItems().addAll("Male","Female","Others");
        userTypeComboBox.getItems().addAll("Student","Faulty","Registrar","Head Of Department", "Director Genaral","Finance Officer", "Clerk");
    }    

    @FXML
    private void createAccountOnClickButon(ActionEvent event) {
    }

    @FXML
    private void previousPageOnClickButon(ActionEvent event) {
    }

    @FXML
    private void logOutOnClickButon(ActionEvent event) {
    }
    
}
