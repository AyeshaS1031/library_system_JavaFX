package edu.icet.controller;

import Stage.CreateStage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginFormController implements Initializable {



    @FXML
    private Button btnCreateAcc;

    @FXML
    private Button btnLogin;

    @FXML
    private ComboBox<?> cmboRole;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtPassword;

    Stage adminDashboard = CreateStage.createAdminDashboard();
    Stage memberDashboard = CreateStage.createMemberDashboard();

    @FXML
    void btnCreateAccOnAction(ActionEvent event) {
        Stage register = CreateStage.createRegisterStage();
        try {
            register.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Register.fxml"))));
            register.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @FXML
    void btnLoginOnAction(ActionEvent event) {
        if (checkRole().equals("Admin")){
            adminDashboard.show();
        } else if (checkRole().equals("Member")) {
            memberDashboard.show();
        }else if(checkRole().equals(null)){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Select your role!");
            alert.showAndWait();
        }



    }
    public String checkRole(){
        if (cmboRole.getValue().equals("Admin")) {
            return "Admin";
        }else if(cmboRole.getValue().equals("Member")){
            return "Member";
        }
        else {
            return null ;
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList roleList = FXCollections.observableArrayList();
        roleList.add("Admin");
        roleList.add("Member");
        cmboRole.setItems(roleList);

        try {
            adminDashboard.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Admin_dashboard.fxml"))));

            memberDashboard.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Member_dashboard.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
