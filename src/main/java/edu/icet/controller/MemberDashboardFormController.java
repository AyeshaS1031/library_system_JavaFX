package edu.icet.controller;

import com.jfoenix.controls.JFXButton;
import edu.icet.Service.Impl.MemberManagementServiceImpl;
import edu.icet.Service.Impl.RentalManagementServiceImpl;
import edu.icet.Service.MemberManagementService;
import edu.icet.Service.RentalManagementService;
import edu.icet.Stage.CreateStage;
import edu.icet.model.Member;
import edu.icet.model.Rental;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class MemberDashboardFormController implements Initializable {

    @FXML
    private JFXButton btnBrowseBook;

    @FXML
    private JFXButton btnRenewMembership;

    @FXML
    private Label lblMemberExpiryDate;

    @FXML
    private Label lblMemberSinceDate;

    @FXML
    private Label lblActiveRentalCount;

    @FXML
    private Label lblMemberName;

    @FXML
    private Label lblTotalRentalCount;

    private Member loggedInMember;

    Stage browseBook = CreateStage.createBrowseBook();

    RentalManagementService rentalManagementService = new RentalManagementServiceImpl();
    MemberManagementService memberManagementService = new MemberManagementServiceImpl();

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
    void btnRenewMembershipOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {



    }


}
