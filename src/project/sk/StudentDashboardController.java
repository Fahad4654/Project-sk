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
public class StudentDashboardController implements Initializable {

    @FXML
    private Button availableCourseButton;
    @FXML
    private Button enrollButton;
    @FXML
    private Button unenrollButton;
    @FXML
    private Button changeSection;
    @FXML
    private Button appointmentButton;
    @FXML
    private Button viewNoticeButton;
    @FXML
    private Button complainButton;
    @FXML
    private Button createInstallementButton;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void availableCourseOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Student.scene1.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Student.scene1");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void enrollOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Student.scene2.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Student.scene2");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void unenrollOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Student.scene3.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Student.scene3");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void changeSectionOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Student.scene4.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Student.scene4");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void appointmentOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Student.scene5.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Student.scene5");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void viewNoticeOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Student.scene6.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Student.scene6");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void complainOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Student.scene7.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Student.scene7");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void createInstallementOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Student.scene8.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Student.scene8");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }
    
}
