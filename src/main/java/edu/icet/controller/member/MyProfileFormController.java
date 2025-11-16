package edu.icet.controller.member;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import edu.icet.Service.Impl.MemberManagementServiceImpl;
import edu.icet.Service.Impl.RentalManagementServiceImpl;
import edu.icet.Service.MemberManagementService;
import edu.icet.Service.RentalManagementService;
import edu.icet.Stage.CreateStage;
import edu.icet.model.CartItem;
import edu.icet.model.Member;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class MyProfileFormController {

    RentalManagementService rentalManagementService = new RentalManagementServiceImpl();
    MemberManagementService memberManagementService = new MemberManagementServiceImpl();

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
    private JFXButton btnUpdateAddress;

    @FXML
    private JFXButton btnUpdatePassword;

    @FXML
    private JFXButton btnUpdatePersonalDtl;

    @FXML
    private Label lblMemberID;

    @FXML
    private Label lblMemberName;

    @FXML
    private Label lblMemberSince;

    @FXML
    private Label lblTotalActiveRentals;

    @FXML
    private Label lblTotalBooksRented;

    @FXML
    private JFXTextField txtCity;

    @FXML
    private JFXTextField txtConfirmNewPw;

    @FXML
    private JFXTextField txtContact;

    @FXML
    private JFXTextField txtEmail;

    @FXML
    private JFXTextField txtCurrentPw;

    @FXML
    private JFXTextField txtFullName;

    @FXML
    private JFXTextField txtNewPw;

    @FXML
    private JFXTextField txtState;

    @FXML
    private JFXTextField txtStreetAdrs;

    Stage memberDashboard = CreateStage.createMemberDashboard();
    Stage browseBook = CreateStage.createBrowseBook();
    Stage myRentals = CreateStage.createMyRentals();
    Stage myProfile = CreateStage.createMyProfile();
    Stage memberCart = CreateStage.createMemberCart();

    @FXML
    void btnBrowseBookOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/browse_book.fxml"));
            browseBook.setScene(new Scene(loader.load()));
            BrowseBookFormController controller = loader.getController();
            controller.setMember(member);
            browseBook.show();

            myProfile.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnCartOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/member_cart.fxml"));
            memberCart.setScene(new Scene(loader.load()));
            MemberCartFormController controller=loader.getController();
            controller.setMember(member);
            controller.setCart(cartItems);
            memberCart.show();

            myProfile.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnLogOutOnAction(ActionEvent event) {

    }
    @FXML
    void btnMemberDashboardOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/member_dashboard.fxml"));
            memberDashboard.setScene(new Scene(loader.load()));
            MemberDashboardFormController controller = loader.getController();
            controller.setMember(member);
            controller.setCart(cartItems);
            memberDashboard.show();

            myProfile.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnMyRentalsOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/member_rentals.fxml"));
            myRentals.setScene(new Scene(loader.load()));
            MemberRentalsFormController controller = loader.getController();
            controller.setMember(member);
            myRentals.show();

            myProfile.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnNotificationOnAction(ActionEvent event) {

    }

    @FXML
    void btnUpdateAddressOnAction(ActionEvent event) {
        String address = txtStreetAdrs.getText() +", "+ txtCity.getText()+", "+ txtState.getText();

        boolean isUpdateInfo = memberManagementService.updateAddressDetails(member.getMemberId(), address);
        if(isUpdateInfo){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Personal details updated successfully!");
        }else{
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Try again!");
        }
        clearaddressfields();
    }

    private void clearaddressfields() {
        txtStreetAdrs.setText(null);
        txtCity.setText(null);
        txtState.setText(null);
    }

    @FXML
    void btnUpdatePasswordOnAction(ActionEvent event) {
        if (txtCurrentPw.getText().equals(member.getPassword()) && txtNewPw.getText().equals(txtConfirmNewPw.getText())){
            boolean isUpdatePw = memberManagementService.updatePassword(txtConfirmNewPw.getText(), member.getMemberId());
            if(isUpdatePw){
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setContentText("password updated successfully!");
            }else{
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Invalid or wrong password. Try again!");
            }
        }
        clearPwFields();
    }

    private void clearPwFields() {
        txtConfirmNewPw.setText(null);
        txtCurrentPw.setText(null);
        txtNewPw.setText(null);
    }

    @FXML
    void btnUpdatePersonalDtlOnAction(ActionEvent event) {
        boolean isUpdateInfo = memberManagementService.updateMemberDetails(member.getMemberId(), txtFullName.getText(), txtEmail.getText(), txtContact.getText());
        if(isUpdateInfo){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Personal details updated successfully!");
        }else{
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Try again!");
        }
        clearInfoFields();
    }

    private void clearInfoFields() {
        txtFullName.setText(null);
        txtEmail.setText(null);
        txtContact.setText(null);
    }


    private Member member= null;


    public void setMember(Member loggedInMember) {
        this.member=loggedInMember;

        setLabels(member);

    }

    private void setLabels(Member member) {
        lblMemberID.setText(String.valueOf(member.getMemberId()));
        lblMemberName.setText(member.getName());
        lblMemberSince.setText(String.valueOf(member.getMembershipDate()));

        lblTotalBooksRented.setText(String.valueOf(rentalManagementService.getTotalRentalCount(member.getMemberId())));
        lblTotalActiveRentals.setText(String.valueOf(rentalManagementService.getActiveRentalCount(member.getMemberId())));

        LocalDate today= LocalDate.now();
        if (today.isBefore(member.getMembershipExpiryDate())){
            Label status = new Label("Active");
            status.setStyle("-fx-background-color: #00ab14; -fx-background-radius: 5; -fx-font-weight: bold;");
            status.setLayoutX(341);
            status.setLayoutY(205);
        }else{
            Label status = new Label("De-Active");
            status.setStyle("-fx-background-color: #ab0000; -fx-background-radius: 5; -fx-font-weight: bold;");
            status.setLayoutX(341);
            status.setLayoutY(205);
        }
    }

    private List<CartItem> cartItems;


    public void setCart(List<CartItem> cartItems) {
        this.cartItems = cartItems;
    }
}
