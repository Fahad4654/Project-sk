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
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class Registrar_MainPageController implements Initializable {

    @FXML
    private MenuButton accountsButton;
    @FXML
    private MenuItem createAccountButton;
    @FXML
    private MenuItem deleteAccountButton;
    @FXML
    private MenuButton profileButton;
    @FXML
    private MenuItem viewProfileButton;
    @FXML
    private MenuItem updateProfileButton;
    @FXML
    private MenuButton noticeButton;
    @FXML
    private MenuItem postNoticeButton;
    @FXML
    private MenuItem deleteNoticeButton;
    @FXML
    private MenuItem editNoticeButton;
    @FXML
    private MenuItem viewNoticeButton;
    @FXML
    private MenuButton billsButton;
    @FXML
    private MenuItem viewBillButton;
    @FXML
    private MenuItem sendBillButton;
    @FXML
    private MenuButton studentsGradeButton;
    @FXML
    private MenuItem viewGradesButton;
    @FXML
    private MenuItem generateGradeReportButton;
    @FXML
    private MenuButton complaintsButton;
    @FXML
    private MenuItem viewComplaintButton;
    @FXML
    private MenuItem createComplaintsButton;
    @FXML
    private MenuButton leaveApplicationsButton;
    @FXML
    private MenuItem applyForLeaveApplicationButton;
    @FXML
    private MenuItem grantLeaveApplicationButton;
    @FXML
    private Button logOutButton;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void createAccountOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("CreateAccountSceneHOD.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("CreateAccount Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void deleteAccountOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_DeleteAccountPage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_DeleteAccountPage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void viewProfileOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_ViewProfile.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_ViewProfile");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void updateProfileOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_UpdateProfile.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_UpdateProfile");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void postNoticeOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_PostNoticePage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_PostNoticePage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void deleteNoticeOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_DeleteNoticePage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_DeleteNoticePage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void editNoticeOnClickButtonButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_EditNoticePage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_EditNoticePage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void viewNoticeOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_viewNoticePage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_viewNoticePage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void viewBillOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_ViewBillPage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_ViewBillPage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void sendBillOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_SendBillPage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_SendBillPage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void viewGradeOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_ViewGradePage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_ViewGradePage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void generateGradeReportOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_GenerateGradePage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_GenerateGradePage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void viewComplaintOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_ViewComplaintPage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_ViewComplaintPage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void createComplaintsOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_CreateComplaintPage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_CreateComplaintPage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void applyForLeaveApplicationOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_ApplyForLeaveApplicationPage"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_ApplyForLeaveApplicationPage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void grantLeaveApplicationOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_GrantLeaveApplicationPage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_GrantLeaveApplicationPage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void logOutOnClickButton(ActionEvent event) throws IOException{
        
    }
    
}
