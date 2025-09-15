/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project.sk;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class HODSceneController implements Initializable {

    @FXML
    private AnchorPane HODAnchorpanel;
    @FXML
    private Label userLabel;
    @FXML
    private Label userID;
    @FXML
    private MenuButton acoountMenuButton;
    @FXML
    private MenuItem createAccountButton;
    @FXML
    private MenuItem updateAccountButton;
    @FXML
    private MenuItem deleteAccountButton;
    @FXML
    private MenuButton noticeMenuButton;
    @FXML
    private MenuItem viewNoticeButton;
    @FXML
    private MenuItem createNoticeButton;
    @FXML
    private MenuItem updateNoticeButton;
    @FXML
    private MenuItem deleteNoticeButton;
    @FXML
    private Button facultySelectionButton;
    @FXML
    private MenuButton documentsMenuButton;
    @FXML
    private MenuItem createDocumentButton;
    @FXML
    private MenuItem editDocumentButton;
    @FXML
    private MenuItem deleteDocumentButton;
    @FXML
    private MenuButton reportMenuButton;
    @FXML
    private MenuItem StudentReportButton;
    @FXML
    private MenuItem facultyReportButton;
    @FXML
    private MenuButton complainMenuButton;
    @FXML
    private MenuItem viewComplainButton;
    @FXML
    private MenuItem createComplainButton;
    @FXML
    private MenuButton courseMenuButton;
    @FXML
    private MenuItem createCoursesButton;
    @FXML
    private MenuItem updateCoursesButton;
    @FXML
    private MenuItem deleteCoursesButton;
    @FXML
    private MenuButton leaveAppMenuButton;
    @FXML
    private MenuItem createApplicationButton;
    @FXML
    private MenuItem viewApplicationButton;
    @FXML
    private Button logOut;
    @FXML
    private Label usernameLabel;
    @FXML
    private Label userDept;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void createAccountButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("CreateAccountSceneHOD.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Create Account Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void updateAccountButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("EditScene.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Edit Account Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void deleteAccountButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("DeleteAccountScene.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Delete Account Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void viewNoticeButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_ViewNotice.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("ViewNotice Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void createNoticeButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_PostNotice.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Create Notice Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();

    }

    @FXML
    private void updateNoticeButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_EditNotice.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Update Notice Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void deleteNoticeButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_DeleteNotice.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Update Notice Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void facultySelectionButtonOnClick(ActionEvent event) {
    }

    @FXML
    private void createDocumentButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("create_Document.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("create_Document Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void editDocumentButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Edit_Document.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Edit_Document Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void deleteDocumentButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Delete_Document.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Delete_Document Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void StudentReportButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_ViewGradePage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("ViewGradePage Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void facultyReportButtonOnClick(ActionEvent event) {
    }

    @FXML
    private void viewComplainButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_ViewComplaintPage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_ViewComplaintPage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void createComplainButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_CreateComplaintPage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("CreateComplaintPage Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void createCoursesButtonOnClick(ActionEvent event) {
    }

    @FXML
    private void updateCoursesButtonOnClick(ActionEvent event) {
    }

    @FXML
    private void deleteCoursesButtonOnClick(ActionEvent event) {
    }

    @FXML
    private void createApplicationButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_LeaveApplication.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Login Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void viewApplicationButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("Registrar_GrantLeaveApplicationPage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Registrar_GrantLeaveApplicationPage");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void logOutButtonOnClick(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FXMLDocument.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("Login Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
        
    }

    void initData(String text, String text0, String value) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}
