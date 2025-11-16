package edu.icet.controller.member;

import com.jfoenix.controls.JFXButton;
import edu.icet.Service.Impl.MemberManagementServiceImpl;
import edu.icet.Service.Impl.RentalManagementServiceImpl;
import edu.icet.Service.MemberManagementService;
import edu.icet.Service.RentalManagementService;
import edu.icet.Stage.CreateStage;
import edu.icet.model.ActiveRental;
import edu.icet.model.CartItem;
import edu.icet.model.Member;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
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
    private List<CartItem> cartItems;

    Stage dashboard = CreateStage.createMemberDashboard();
    Stage browseBook = CreateStage.createBrowseBook();
    Stage myRentals = CreateStage.createMyRentals();
    Stage myProfile = CreateStage.createMyProfile();
    Stage memberCart = CreateStage.createMemberCart();

    RentalManagementService rentalManagementService = new RentalManagementServiceImpl();
    MemberManagementService memberManagementService = new MemberManagementServiceImpl();

    public void setMember(Member member) {
        this.loggedInMember = member;
        setLables(loggedInMember);
        loadActiveRentals(loggedInMember.getMemberId());

    }

    private void setLables(Member loggedInMember) {
        if (loggedInMember != null) {
            lblMemberName.setText(loggedInMember.getName());

            lblActiveRentalCount.setText(String.valueOf(rentalManagementService.getActiveRentalCount(loggedInMember.getMemberId())));
            lblTotalRentalCount.setText(String.valueOf(rentalManagementService.getTotalRentalCount(loggedInMember.getMemberId())));

            lblMemberSinceDate.setText(String.valueOf(loggedInMember.getMembershipDate()));
            lblMemberExpiryDate.setText(String.valueOf(loggedInMember.getMembershipExpiryDate()));
            checkMembershipStatus();
        }
    }

    private void checkMembershipStatus() {
        LocalDate expiryDate = loggedInMember.getMembershipExpiryDate();
        LocalDate today = LocalDate.now();

        if(today.isBefore(expiryDate)){
            lblMemberExpiryDate.setStyle("-fx-text-fill: green;");
            btnRenewMembership.setDisable(true);
        } else if (today.isAfter(expiryDate)) {
            lblMemberExpiryDate.setStyle("-fx-text-fill: red;");
            btnRenewMembership.setDisable(false);
        }else if (ChronoUnit.DAYS.between(today,expiryDate)<30){
            lblMemberExpiryDate.setStyle("-fx-text-fill: orange;");
            btnRenewMembership.setDisable(false);
        }
    }

    @FXML
    void btnRenewMembershipOnAction(ActionEvent event) {
        boolean isRenew = memberManagementService.renewMemberShip(loggedInMember.getMemberId());
        if (isRenew){
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Membership Renewed for 1 year!");
            alert.showAndWait();

            loggedInMember.setMembershipExpiryDate(loggedInMember.getMembershipExpiryDate().plusYears(1));
            lblMemberExpiryDate.setText(String.valueOf(loggedInMember.getMembershipExpiryDate()));
            checkMembershipStatus();
        }else {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Failed to Renew Membership!!");
            alert.showAndWait();
        }

    }

    @FXML
    void btnBrowseBookOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/browse_book.fxml"));
            browseBook.setScene(new Scene(loader.load()));
            BrowseBookFormController controller = loader.getController();
            controller.setMember(loggedInMember);
            browseBook.show();

            dashboard.close();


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
            controller.setMember(loggedInMember);
            controller.setCart(cartItems);
            memberCart.show();

            dashboard.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    void btnLogOutOnAction(ActionEvent event) {

    }

    @FXML
    void btnMyProfileOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/member_profile.fxml"));
            myProfile.setScene(new Scene(loader.load()));
            MyProfileFormController controller = loader.getController();
            controller.setMember(loggedInMember);
            System.out.println(loggedInMember);
            myProfile.show();

            dashboard.close();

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
            controller.setMember(loggedInMember);
            System.out.println(loggedInMember);
            myRentals.show();

            dashboard.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    void btnNotificationOnAction(ActionEvent event) {

    }



    private void loadActiveRentals(int memberId) {
        List<ActiveRental> activeRentals = rentalManagementService.getActiveRentalsByMemberId(memberId);

        for (ActiveRental activeRental : activeRentals) {
            AnchorPane card = createRentalCard(activeRental);
            vboxActiveRentals.getChildren().add(card);
        }


    }

    private AnchorPane createRentalCard(ActiveRental activeRental) {
        AnchorPane card = new AnchorPane();
        card.setPrefSize(500, 120);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #cccccc; -fx-padding: 10;");

        Label title = new Label(activeRental.getTitle());
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        title.setLayoutX(20);
        title.setLayoutY(20);

        Label dueDate;
        if(LocalDate.now().isAfter(activeRental.getDueDate())) {
            dueDate = new Label("Overdue: " + activeRental.getDueDate());
            dueDate.setStyle("-fx-text-fill: #ff0000 ; -fx-font-weight: bold;");
            dueDate.setLayoutX(20);
            dueDate.setLayoutY(50);
        }else{
            dueDate = new Label("Due: " + activeRental.getDueDate());
            dueDate.setLayoutX(20);
            dueDate.setLayoutY(50);
        }

        Label status = new Label(String.valueOf(activeRental.getStatus()));
        status.setLayoutX(400);
        status.setLayoutY(20);
        status.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");

        card.getChildren().addAll(title, dueDate, status);
        return card;
    }

    public void setCart(List<CartItem> cartItems) {
        this.cartItems=cartItems;
    }
}
