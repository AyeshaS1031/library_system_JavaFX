package edu.icet.controller.member;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXComboBox;
import edu.icet.Service.Impl.RentalManagementServiceImpl;
import edu.icet.Service.RentalManagementService;
import edu.icet.model.Member;
import edu.icet.model.Rental;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class MemberRentalsFormController implements Initializable {
    ObservableList<Rental> myRentalList = FXCollections.observableArrayList();

    RentalManagementService rentalManagementService = new RentalManagementServiceImpl();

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
    private JFXComboBox<?> cmboFilterBy;

    @FXML
    private Label lblMemberName;

    @FXML
    private TableView<Rental> tblMyRentals;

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


    Member member;
    public void setMember(Member loggedInMember) {
        this.member=loggedInMember;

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
    void cmboFilterByOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colBook.setCellValueFactory(new PropertyValueFactory<>("title"));
        colCheckOutDate.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colReturnDate.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadTableRentals();


    }

    private void loadTableRentals() {
        myRentalList.clear();
        myRentalList = rentalManagementService.getAllRentals(member.getMemberId());
        tblMyRentals.setItems(myRentalList);
    }


}
