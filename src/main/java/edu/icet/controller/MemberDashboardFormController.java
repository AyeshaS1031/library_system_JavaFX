package edu.icet.controller;

import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class MemberDashboardFormController implements Initializable {

    @FXML
    private JFXButton btnBrowseBook;

    @FXML
    private JFXButton btnRenewMembership;

    @FXML
    private Label lblActiveRentalCount;

    @FXML
    private Label lblMemberName;

    @FXML
    private Label lblTotalRentalCount;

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
