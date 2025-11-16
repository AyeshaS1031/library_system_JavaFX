package edu.icet.controller.member;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXComboBox;
import edu.icet.Service.Impl.MemberManagementServiceImpl;
import edu.icet.Service.Impl.RentalManagementServiceImpl;
import edu.icet.Service.MemberManagementService;
import edu.icet.Service.RentalManagementService;
import edu.icet.Stage.CreateStage;
import edu.icet.model.CartItem;
import edu.icet.model.Member;
import edu.icet.model.RentalTable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class MemberRentalsFormController implements Initializable {
    ObservableList<RentalTable> myRentalList = FXCollections.observableArrayList();

    RentalManagementService rentalManagementService = new RentalManagementServiceImpl();
    MemberManagementService memberManagementService = new MemberManagementServiceImpl();

    Stage memberDashboard = CreateStage.createMemberDashboard();
    Stage browseBook = CreateStage.createBrowseBook();
    Stage myRentals = CreateStage.createMyRentals();
    Stage myProfile = CreateStage.createMyProfile();
    Stage memberCart = CreateStage.createMemberCart();

    @FXML
    private JFXButton btnMemberDashboard;

    @FXML
    private JFXButton btnBrowseBook;

    @FXML
    private JFXButton btnCart;

    @FXML
    private JFXButton btnLogOut;

    @FXML
    private JFXButton btnMyProfile;

    @FXML
    private JFXButton btnNotification;

    @FXML
    private JFXComboBox<?> cmboFilterBy;

    @FXML
    private Label lblMemberName;

    @FXML
    private TableView<RentalTable> tblMyRentals;

    @FXML
    private VBox vboxActiveRentals;


    @FXML
    private TableColumn<?, ?> colBook;

    @FXML
    private TableColumn<?, ?> colCheckOutDate;

    @FXML
    private TableColumn<?, ?> colDueDate;

    @FXML
    private TableColumn<?, ?> colReturnDate;

    @FXML
    private TableColumn<?, ?> colStatus;


    private Member member;
    private List<CartItem> cartItems;
    public void setMember(Member loggedMember) {
        this.member = loggedMember ;
        loadTableRentals();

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

            myRentals.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnBrowseBookOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/browse_book.fxml"));
            browseBook.setScene(new Scene(loader.load()));
            BrowseBookFormController controller = loader.getController();
            controller.setMember(member);
            browseBook.show();
            myRentals.close();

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

            myRentals.close();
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
            controller.setMember(member);
            controller.setCart(cartItems);
            myProfile.show();
            myRentals.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @FXML
    void btnNotificationOnAction(ActionEvent event) {

    }

    @FXML
    void cmboFilterByOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        colBook.setCellValueFactory(new PropertyValueFactory<>("title"));
        colCheckOutDate.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colReturnDate.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void loadTableRentals() {
        myRentalList.clear();
        myRentalList = rentalManagementService.getAllRentals(member.getMemberId());
        tblMyRentals.setItems(myRentalList);
    }


    public void setCart(List<CartItem> booksInCart) {
        this.cartItems= booksInCart;
    }
}
