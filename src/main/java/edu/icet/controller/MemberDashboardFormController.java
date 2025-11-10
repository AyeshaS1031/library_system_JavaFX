package edu.icet.controller;

import com.jfoenix.controls.JFXButton;
import edu.icet.Service.Impl.RentalManagementServiceImpl;
import edu.icet.Service.RentalManagementService;
import edu.icet.Stage.CreateStage;
import edu.icet.model.Member;
import edu.icet.model.Rental;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class MemberDashboardFormController {

    @FXML
    private JFXButton btnBrowseBook;

    @FXML
    private JFXButton btnCart;

    @FXML
    private JFXButton btnLogOut;

    @FXML
    private JFXButton btnMyProfile;

    @FXML
    private JFXButton btnMyRentals;

    @FXML
    private JFXButton btnNotification;

    @FXML
    private JFXButton btnRenewMembership;

    @FXML
    private Label lblActiveRentalCount;

    @FXML
    private Label lblMemberExpiryDate;

    @FXML
    private Label lblMemberName;

    @FXML
    private Label lblMemberSinceDate;

    @FXML
    private Label lblTotalRentalCount;
    
    @FXML
    private VBox vboxActiveRentals;


    private Member loggedInMember;

    Stage browseBook = CreateStage.createBrowseBook();

    RentalManagementService rentalManagementService = new RentalManagementServiceImpl();

    public void setMember(Member member) {
        this.loggedInMember = member;
        System.out.println(loggedInMember);

        if (loggedInMember!= null){
            lblMemberName.setText(loggedInMember.getName());
            lblActiveRentalCount.setText(String.valueOf(rentalManagementService.getActiveRentalCount(loggedInMember.getMemberId())));

            lblTotalRentalCount.setText(String.valueOf(rentalManagementService.getTotalRentalCount(loggedInMember.getMemberId())));

            lblMemberSinceDate.setText(String.valueOf(loggedInMember.getMembershipDate()));
            lblMemberExpiryDate.setText(String.valueOf(loggedInMember.getMembershipExpiry()));
        }
    }

    @FXML
    void btnBrowseBookOnAction(ActionEvent event) {

    }

    @FXML
    void btnCartOnAction(ActionEvent event) {

    }

    @FXML
    void btnLogOutOnAction(ActionEvent event) {

    }

    @FXML
    void btnMyProfileOnAction(ActionEvent event) {

    }

    @FXML
    void btnMyRentalsOnAction(ActionEvent event) {

    }

    @FXML
    void btnNotificationOnAction(ActionEvent event) {

    }

    @FXML
    void btnRenewMembershipOnAction(ActionEvent event) {

    }

    private void loadActiveRentals(int memberId) {
        List<Rental> activeRentals = rentalManagementService.getActiveRentalsByMemberId(memberId);


    }


}
