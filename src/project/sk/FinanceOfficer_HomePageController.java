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
public class FinanceOfficer_HomePageController implements Initializable {

    @FXML
    private MenuButton paymentButton;
    @FXML
    private MenuItem checkPaymentButton;
    @FXML
    private MenuItem generatePaymentButton;
    @FXML
    private MenuButton profileButton;
    @FXML
    private MenuItem checkSalaryButton;
    @FXML
    private MenuItem updateSalaryButton;
    @FXML
    private Button logOutButton;
    @FXML
    private MenuButton noticeButton1;
    @FXML
    private MenuItem postNoticeButton;
    @FXML
    private MenuItem deleteNoticeButton;
    @FXML
    private MenuItem editNoticeButton;
    @FXML
    private MenuItem viewNoticeButton;
    @FXML
    private Button monthlyStatementButton;
    @FXML
    private Button complaintButton;
    @FXML
    private Button leaveApplicationButton;
    @FXML
    private Button takeBillButton3;
    @FXML
    private Button payBillButton;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void checkPaymentOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_CheckPayment.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("CheckPayment Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void generatePaymentOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_CheckPayment.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("CheckPayment Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void checkSalaryOnClickButton(ActionEvent event)throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_GeneratePaymentReport.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("GeneratePaymentReport Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void updateSalaryOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_UpdateSalary.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("UpdateSalary Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void logOutOnClickButton(ActionEvent event) {
    }

    @FXML
    private void postNoticeOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_PostNotice.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("PostNotice Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void deleteNoticeOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_DeleteNotice.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("DeleteNotice Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void editNoticeOnClickButtonButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_EditNotice.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("EditNotice Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void viewNoticeOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_ViewNotice.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("ViewNotice Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void monthlyStatementOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_MonthlyStatement.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("MonthlyStatement Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void complaintOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_ComplaintPage.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("ComplaintPage Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void leaveApplicationOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_LeaveApplication.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("LeaveApplication Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void takeBillOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_TakeBills.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("TakeBills Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }

    @FXML
    private void payBillOnClickButton(ActionEvent event) throws IOException{
        
        Parent fileChooserViewParent = FXMLLoader.load(getClass().getResource("FinanceOfficer_PayBills.fxml"));
        Scene fileChooserViewScene = new Scene(fileChooserViewParent);
        Stage newWindow  = new Stage();
        newWindow.setTitle("PayBills Page");
        newWindow.setScene(fileChooserViewScene);
        newWindow.show();
    }
    
}
