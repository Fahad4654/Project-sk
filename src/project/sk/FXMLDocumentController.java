/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project.sk;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.Scanner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class FXMLDocumentController implements Initializable {

    private ArrayList<Integer> Id;
    private ArrayList<String> Pass;
    private ArrayList<String> UserType;
    @FXML
    private Label label;
    @FXML
    private TextField loginid;
    @FXML
    private TextField loginPassword;
    @FXML
    private ComboBox<String> loginUserComboBox;
    @FXML
    private Label label1;
    @FXML
    private Label label11;
    @FXML
    private Label loginTextArea;
    @FXML
    private Button login;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        loginUserComboBox.getItems().addAll("Student","Faculty","Head of Department", "Registrar","Finance Officer","Director General","Clerk");
        
        Id = new ArrayList<>();
        Pass = new ArrayList<>();
        UserType = new ArrayList<>();
        File userFile = new File("filename.txt");
        String data = null;
       try {
            Scanner myReader = new Scanner(userFile);
            while (myReader.hasNextLine()) {
                data = myReader.nextLine();
                String[] arrOfStr = data.split(",",3);
                Id.add(Integer.parseInt(arrOfStr[0]));
                Pass.add(arrOfStr[1]);
                UserType.add(arrOfStr[2]);
            }
        myReader.close();
        } 
        catch (FileNotFoundException e) {
            loginTextArea.setText("An error occurred.");
        } 
    }    

    @FXML
    private void LoginButtonOnClick(ActionEvent event) throws IOException {
        
            if("".equals(loginid.getText())||"".equals(loginPassword.getText())){
                loginTextArea.setText("Input Data");
            }
            else{
                for(int i=0; i<Id.size();i++){
                    if( Id.get(i).equals(Integer.parseInt(loginid.getText()))){
                        if(Pass.get(i).equals(loginPassword.getText())){
                            if(UserType.get(i).equals(loginUserComboBox.getValue())){
                                loginTextArea.setText("Login Successfull");
                                //Student page load
                                if("Student".equals(UserType.get(i))){
                                    Parent studentparent = FXMLLoader.load(getClass().getResource("StudentDashboard.fxml"));
                                    Scene student = new Scene(studentparent);
                                    Stage studentPage = new Stage();
                                    studentPage.setTitle("Student Page");
                                    studentPage.setScene(student);
                                    studentPage.show();
                                }
                                
                                //Faculty
                                if("Faculty".equals(UserType.get(i))){
                                    Parent facultyparent = FXMLLoader.load(getClass().getResource("facultyPage.fxml"));
                                    Scene faculty = new Scene(facultyparent);
                                    Stage facultyPage = new Stage();
                                    facultyPage.setTitle("Faculty Page");
                                    facultyPage.setScene(faculty);
                                    facultyPage.show();
                                }
                                
                                //Head of Department
                                if("Head of Department".equals(UserType.get(i))){
                                    Parent HODparent = FXMLLoader.load(getClass().getResource("HODScene.fxml"));
                                    Scene HOD = new Scene(HODparent);
                                    Stage HODPage = new Stage();
                                    HODPage.setTitle("Faculty Page");
                                    HODPage.setScene(HOD);
                                    HODPage.show();
                                }
                                
                                //"Registrar"
                                if("Registrar".equals(UserType.get(i))){
                                    Parent Registrarparent = FXMLLoader.load(getClass().getResource("Registrar_MainPage.fxml"));
                                    Scene Registrar = new Scene(Registrarparent);
                                    Stage RegistrarPage = new Stage();
                                    RegistrarPage.setTitle("Registrar Page");
                                    RegistrarPage.setScene(Registrar);
                                    RegistrarPage.show();
                                }
                                
                                //"Finance Officer",
                                if("Finance Officer".equals(UserType.get(i))){
                                    Parent FinanceOfficerparent = FXMLLoader.load(getClass().getResource("FinanceOfficer_HomePage.fxml"));
                                    Scene FinanceOfficer = new Scene(FinanceOfficerparent);
                                    Stage FinanceOfficerPage = new Stage();
                                    FinanceOfficerPage.setTitle("Finance Officer Page");
                                    FinanceOfficerPage.setScene(FinanceOfficer);
                                    FinanceOfficerPage.show();
                                }
                                
                                //"Director General",
                                if("Director General".equals(UserType.get(i))){
                                    Parent DirectorGeneralparent = FXMLLoader.load(getClass().getResource("directorGeneralPage.fxml"));
                                    Scene DirectorGeneral = new Scene(DirectorGeneralparent);
                                    Stage DirectorGeneralPage = new Stage();
                                    DirectorGeneralPage.setTitle("Director General Page");
                                    DirectorGeneralPage.setScene(DirectorGeneral);
                                    DirectorGeneralPage.show();
                                }
                                
                                //"Clerk"
                                if("Clerk".equals(UserType.get(i))){
                                    Parent Clerkparent = FXMLLoader.load(getClass().getResource("clerkDashboard.fxml"));
                                    Scene Clerk = new Scene(Clerkparent);
                                    Stage ClerkPage = new Stage();
                                    ClerkPage.setTitle("Clerk Page");
                                    ClerkPage.setScene(Clerk);
                                    ClerkPage.show();
                                }
                                break;
                            }
                            else{
                                loginTextArea.setText("User Type didn't match");
                                break;
                            }    
                        }
                        else {
                            loginTextArea.setText("Password didn't match");
                            break;
                            }
                    }
                    else{
                        loginTextArea.setText("Try again!! User not found");
                    }
            }

       
        loginid.setText(null);
        loginPassword.setText(null);
        loginUserComboBox.setValue(null);
        }
    }
    

    @FXML
    private void guestLoginButtonOnClick(ActionEvent event) throws IOException{
        

        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("GuestScene.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Guest Scene");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }
}
