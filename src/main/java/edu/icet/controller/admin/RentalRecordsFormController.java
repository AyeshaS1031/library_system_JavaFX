package edu.icet.controller.admin;

import com.jfoenix.controls.JFXButton;
import edu.icet.Service.Impl.RentalManagementServiceImpl;
import edu.icet.Service.RentalManagementService;
import edu.icet.model.Rental;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class RentalRecordsFormController implements Initializable {

    @FXML
    private JFXButton btnAdminDashboard;

    @FXML
    private JFXButton btnIssueBooks;

    @FXML
    private JFXButton btnLogout;

    @FXML
    private JFXButton btnManageBooks;

    @FXML
    private JFXButton btnManageMembers;

    @FXML
    private JFXButton btnRecords;

    @FXML
    private JFXButton btnReports;

    @FXML
    private JFXButton btnRequests;

    @FXML
    private JFXButton btnReturnBooks;

    @FXML
    private JFXButton btnSettings;

    @FXML
    private TableColumn<?, ?> colBookId;

    @FXML
    private TableColumn<?, ?> colDueDate;

    @FXML
    private TableColumn<?, ?> colFine;

    @FXML
    private TableColumn<?, ?> colIssueDate;

    @FXML
    private TableColumn<?, ?> colMemberId;

    @FXML
    private TableColumn<?, ?> colRentalId;

    @FXML
    private TableColumn<?, ?> colRentalStatus;

    @FXML
    private TableColumn<?, ?> colReturnDate;

    @FXML
    private TableView<Rental> tblRentals;

    ObservableList<Rental> rentalRecords = FXCollections.observableArrayList();
    RentalManagementService rentalManagementService  = new RentalManagementServiceImpl();

    @FXML
    void btnAdminDashboardOnAction(ActionEvent event) {

    }

    @FXML
    void btnIssueBooksOnAction(ActionEvent event) {

    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) {

    }

    @FXML
    void btnManageBooksOnAction(ActionEvent event) {

    }

    @FXML
    void btnManageMembersOnAction(ActionEvent event) {

    }

    @FXML
    void btnRecordsOnAction(ActionEvent event) {

    }

    @FXML
    void btnReportsOnAction(ActionEvent event) {

    }

    @FXML
    void btnRequestsOnAction(ActionEvent event) {

    }

    @FXML
    void btnReturnBooksOnAction(ActionEvent event) {

    }

    @FXML
    void btnSettingsOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


        colRentalId.setCellValueFactory(new PropertyValueFactory<>("rentalId"));
        colMemberId.setCellValueFactory(new PropertyValueFactory<>("memberId"));
        colBookId.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        colIssueDate.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colReturnDate.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        colFine.setCellValueFactory(new PropertyValueFactory<>("fine"));
        colRentalStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadTable();

    }

    private void loadTable() {
        rentalRecords.clear();
        rentalRecords = rentalManagementService.getAllRentals();
        tblRentals.setItems(rentalRecords);

    }
}
