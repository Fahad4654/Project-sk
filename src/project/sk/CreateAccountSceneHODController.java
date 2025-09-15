/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project.sk;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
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
public class CreateAccountSceneHODController implements Initializable {

    @FXML
    private TextField idTextField;
    @FXML
    private TextField nameTextField;
    @FXML
    private TextField contactTextField;
    @FXML
    private TextField addressTextField;
    @FXML
    private ComboBox<String> departmentComboBox;
    @FXML
    private ComboBox<String> genderComboBox;
    @FXML
    private DatePicker datePicker;
    @FXML
    private TextField passwordTextField;
    @FXML
    private ComboBox<String> userTypeComboBox;
    @FXML
    private Button createAccountButton;
    @FXML
    private Button cancelButton;
    
    private ArrayList<Student>studArr;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        userTypeComboBox.getItems().addAll("Student","Faculty","Head of Department", 
                "Registrar","Finance Officer","Director General","Clerk");
        departmentComboBox.getItems().addAll("Fine Arts", "Dramatic Arts", "Cinamatography", "Music", "Dance");
        genderComboBox.getItems().addAll("Male", "Female","Others");
        studArr = new ArrayList<Student>();
        
    }    

    @FXML
    private void createAccountButtonOnClick(ActionEvent event) {
        if ("Student".equals(userTypeComboBox.getValue())){
            try {
                File f = new File("student.txt");
                FileWriter fw;

                if(f.exists()){
                    fw = new FileWriter(f,true);
                }
                else {
                    fw = new FileWriter(f);
                    String str= new String();
                    str+=idTextField.getText()+","+nameTextField.getText()+","+passwordTextField.getText()+","+      
                    datePicker.getValue()+","+genderComboBox.getValue()+","+departmentComboBox.getValue()+","+
                    addressTextField.getText()+","+contactTextField.getText()+"\n";
                    fw.write(str);
                    fw.close();
                }
            } 
            catch (IOException ex) {
                
                //SHOW ex.toString() IN AN ALERT
            }
        }
        else if ("Faculty".equals(userTypeComboBox.getValue())){
            
        }
        else if ("Head of Department".equals(userTypeComboBox.getValue())){
            
        }
        else if ("Registrar".equals(userTypeComboBox.getValue())){
            
        }
        else if ("Finance Officer".equals(userTypeComboBox.getValue())){
            
        }
        else if ("Director General".equals(userTypeComboBox.getValue())){
            
        }
        else if ("Clerk".equals(userTypeComboBox.getValue())){
            
        }
    }

    @FXML
    private void cancelButtonOnClick(ActionEvent event) {
    }
    
}
