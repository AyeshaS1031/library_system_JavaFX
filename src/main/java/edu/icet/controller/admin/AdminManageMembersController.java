package edu.icet.controller.admin;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import edu.icet.Service.Impl.MemberManagementServiceImpl;
import edu.icet.Service.MemberManagementService;
import edu.icet.Stage.CreateStage;
import edu.icet.model.Member;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AdminManageMembersController implements Initializable {


    @FXML
    private JFXButton btnAddMember;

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
    private JFXComboBox<?> cmboFilterBy;

    @FXML
    private TableColumn<?, ?> colAddress;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private TableColumn<?, ?> colMemberId;

    @FXML
    private TableColumn<?, ?> colMemberName;

    @FXML
    private TableColumn<?, ?> colMemberSince;

    @FXML
    private TableColumn<?, ?> colMembershipExpiry;

    @FXML
    private TableColumn<?, ?> colPhone;

    @FXML
    private TableView<Member> tblMembers;

    @FXML
    private JFXTextField txtSearchMember;

    ObservableList <Member> members = FXCollections.observableArrayList();

    MemberManagementService memberManagementService = new MemberManagementServiceImpl();

    Stage popupStage = CreateStage.createPopUp();

    @FXML
    void btnAddMemberOnAction(ActionEvent event) {
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/admin_add_member.fxml"));
            popupStage.setScene(new Scene(loader.load()));

            AddMemberFormController controller = loader.getController();
            controller.setManageMemberFormController(this);

            popupStage.centerOnScreen();
            popupStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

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

    @FXML
    void cmboFilterByOnAction(ActionEvent event) {

    }

    @FXML
    void txtSearchMemberOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colMemberId.setCellValueFactory(new PropertyValueFactory<>("memberId"));
        colMemberName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colMemberSince.setCellValueFactory(new PropertyValueFactory<>("membershipDate"));
        colMembershipExpiry.setCellValueFactory(new PropertyValueFactory<>("membershipExpiryDate"));

        loadTable();
    }

    public void loadTable() {
        members.clear();
        members = memberManagementService.getAllMembers();
        tblMembers.setItems(members);
    }
}
