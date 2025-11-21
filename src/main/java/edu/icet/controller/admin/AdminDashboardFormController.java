package edu.icet.controller.admin;

import com.jfoenix.controls.JFXButton;
import edu.icet.Service.BookManagementService;
import edu.icet.Service.Impl.BookManagementServiceImpl;
import edu.icet.Service.Impl.MemberManagementServiceImpl;
import edu.icet.Service.Impl.RentalManagementServiceImpl;
import edu.icet.Service.MemberManagementService;
import edu.icet.Service.RentalManagementService;
import edu.icet.Stage.CreateStage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AdminDashboardFormController implements Initializable {

    @FXML
    private JFXButton btnIssueBooks;

    @FXML
    private JFXButton btnLogout;

    @FXML
    private JFXButton btnManageBooks;

    @FXML
    private JFXButton btnManageMembers;

    @FXML
    private JFXButton btnReports;

    @FXML
    private JFXButton btnRequests;

    @FXML
    private JFXButton btnReturnBooks;

    @FXML
    private JFXButton btnSettings;

    @FXML
    private Label lblTotalActiveRentals;

    @FXML
    private Label lblTotalBooks;

    @FXML
    private Label lblTotalMembers;

    @FXML
    private Label lblTotalOverDues;

    @FXML
    private JFXButton btnRecords;

    @FXML
    private VBox vBoxRecentActivity;

    BookManagementService bookManagementService = new BookManagementServiceImpl();

    MemberManagementService memberManagementService = new MemberManagementServiceImpl();

    RentalManagementService rentalManagementService = new RentalManagementServiceImpl();

    Stage adminStage = CreateStage.createAdminStage();
    Stage popUpStage = CreateStage.createPopUp();

    private void setLabels(){

        lblTotalBooks.setText(String.valueOf(bookManagementService.getTotalBookCount()));
        lblTotalMembers.setText(String.valueOf(memberManagementService.getTotalMemberCount()));
        lblTotalActiveRentals.setText(String.valueOf(rentalManagementService.getTotalActiveRentalCount()));
        lblTotalOverDues.setText(String.valueOf(rentalManagementService.getOverDueCount()));
    }

    @FXML
    void btnIssueBooksOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/admin_issue_book.fxml"));
            popUpStage.setScene(new Scene(loader.load()));

            AdminIssueBookFormController controller = loader.getController();
            controller.setDashboardController(this);

            popUpStage.centerOnScreen();
            popUpStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnRecordsOnAction(ActionEvent event) {
        try {
            adminStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/admin_rental_records.fxml"))));
            adminStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) {

    }

    @FXML
    void btnManageBooksOnAction(ActionEvent event) {
        try {
           adminStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/admin_manage_books.fxml")))); ;
           adminStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    void btnManageMembersOnAction(ActionEvent event) {
        try {
            adminStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/admin_manage_members.fxml")))); ;
            adminStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    void btnReportsOnAction(ActionEvent event) {

    }

    @FXML
    void btnRequestsOnAction(ActionEvent event) {
        try {
            adminStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/admin_requests.fxml"))));
            adminStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnReturnBooksOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/admin_return_book.fxml"));
            popUpStage.setScene(new Scene(loader.load()));

            ReturnBookFormController controller = loader.getController();
            controller.setDashboardController(this);

            popUpStage.centerOnScreen();
            popUpStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    void btnSettingsOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
       loadDashboard();
    }

    public void loadDashboard() {
        setLabels();
        displayRecentActivity();
    }

    private void displayRecentActivity() {

    }
}
