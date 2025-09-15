/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project.sk;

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
import javafx.stage.Stage;
/**
 * FXML Controller class
 *
 * @author HP
 */
public class DirectorGeneralPageController implements Initializable {


    @FXML
    private Button makeEventCalenderButton;
    @FXML
    private Button setMeetingButton;
    @FXML
    private Button appointCandidate;
    @FXML
    private Button publishData;
    @FXML
    private Button viewNoticeButton;
    @FXML
    private Button leaveApplicationButton;
    @FXML
    private Button superviseStudentsButton;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    @FXML
    private void makeEventCalenderOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Director_General_Make_Event_Calender.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Director_General_Make_Event_Calender");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void setMeetingOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Director_General_Set_Meeting"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Director_General_Set_Meeting");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void appointCandidateOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Director_General_Appoint_Candidate.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Director_General_Appoint_Candidate");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void publishDataOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Director_General_Termination.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Director_General_Termination");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void viewNoticeButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Director_General_View_Upcoming_Event.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Director_General_View_Upcoming_Event");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void superviseStudentsOnclickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Director_General_Create&View_Notice.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Director_General_Create&View_Notice");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void viewNoticeOnclickButtton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Director_General_Make_Event_Calender.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Director_General_Make_Event_Calender");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

}
