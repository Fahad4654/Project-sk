/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javafxapplication1122;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class FacultyPageController implements Initializable {

    @FXML
    private AnchorPane faculty;
    @FXML
    private Button attendanceButton;
    @FXML
    private Button gradeButton;
    @FXML
    private Button checkStudentProfileButton;
    @FXML
    private Button publishData;
    @FXML
    private Button viewNoticeButton;
    @FXML
    private MenuButton complainMenuButton;
    @FXML
    private MenuItem studentsButton;
    @FXML
    private MenuItem facultyButton;
    @FXML
    private MenuItem othersButton;
    @FXML
    private Button leaveApplicationButton;
    @FXML
    private Button superviseStudentsButton;
    @FXML
    private Button logoutButton;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void attendanceOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Director_General_Appoint_CandFaculty_Attendance.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Faculty_Attendance");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void gradeOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Faculty_Grade.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Faculty_Grade");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void checkStudentProfileOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Faculty_Check_Student_profile.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Faculty_Check_Student_profile");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void publishDataOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Faculty_Publish_Data.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Faculty_Publish_Data");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void viewNoticeOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Faculty_View_Notice.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Faculty_View_Notice");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void studentsOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Faculty_Complain.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Complain");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void facultyOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Faculty_Complain.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Complain");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void othersOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Faculty_Complain.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Complain");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void leaveApplicationOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Faculty_LeaveApplication.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Faculty_LeaveApplication");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void superviseStudentsButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Faculty_SuperviseStudents.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Faculty_SuperviseStudents");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void logOutOnClickButton(ActionEvent event) {
    }
    
}
