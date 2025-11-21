package edu.icet.controller.admin;

import com.jfoenix.controls.JFXButton;
import edu.icet.Service.Impl.RequestManagementServiceImpl;
import edu.icet.Service.RequestManagementService;
import edu.icet.model.Requests;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.awt.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class AllRequestFormController implements Initializable {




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
    private ScrollPane scrollPaneRequests;

    @FXML
    private VBox vBoxRequests;



    List<Requests> requestsList = new ArrayList<>();
    RequestManagementService requestManagementService = new RequestManagementServiceImpl();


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
        loadRequests();
    }

    private void loadRequests() {
        requestsList = requestManagementService.getAllRequests();
        vBoxRequests.getChildren().clear();
        for (Requests request : requestsList) {
            vBoxRequests.getChildren().add(createRequestCard(request));

        }
    }

    private AnchorPane createRequestCard(Requests request) {
        AnchorPane card = new AnchorPane();
        card.setPrefSize(320, 120);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12; -fx-border-radius: 12; -fx-border-color: #e0e0e0; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 6, 0, 0, 2); -fx-padding: 15;");

        VBox content = new VBox(10);
        content.setLayoutX(15);
        content.setLayoutY(15);

        HBox row1 = new HBox();
        row1.setSpacing(15);
        Label type = new Label(request.getRequestType());
        type.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #333333;");

        Label requestDate = new Label(request.getRequestDate().toString());
        requestDate.setStyle("-fx-text-fill: #ff3b30; -fx-font-weight: bold;");

        row1.getChildren().addAll(type, requestDate);

        HBox row2 = new HBox();
        row2.setSpacing(20);
        Label memberId = new Label("Member: " + request.getMemberId());
        memberId.setStyle("-fx-text-fill: #555555;");
        Label bookId = new Label("Book: " + request.getBookId());
        bookId.setStyle("-fx-text-fill: #555555;");

        Label availability = new Label("Available Quantity: " + request.getAvailable_qty());
        availability.setStyle("-fx-text-fill: #00c853; -fx-font-weight: bold;");

        row2.getChildren().addAll(memberId, bookId, availability);

        HBox row3 = new HBox();
        row3.setSpacing(10);
        Button btnApprove = new Button("Approve");
        btnApprove.setStyle("-fx-background-color: #00c853; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 5 15 5 15;");

        Button btnDecline = new Button("Decline");
        btnDecline.setStyle(" -fx-background-color: #d32f2f; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 5 15 5 15;");

        row3.getChildren().addAll(btnApprove, btnDecline);

        content.getChildren().addAll(row1, row2, row3);
        card.getChildren().add(content);

        return card;
    }
}
