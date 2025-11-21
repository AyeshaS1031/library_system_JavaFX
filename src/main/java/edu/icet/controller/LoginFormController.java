package edu.icet.controller;

import edu.icet.Service.Impl.MemberManagementServiceImpl;
import edu.icet.Service.MemberManagementService;
import edu.icet.Stage.CreateStage;
import edu.icet.controller.member.MemberDashboardFormController;
import edu.icet.model.Member;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import javafx.scene.input.MouseEvent;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginFormController implements Initializable {


    @FXML
    private Button btnLogin;

    @FXML
    private ComboBox<?> cmboRole;

    @FXML
    private TextField txtUserID;

    @FXML
    private TextField txtPassword;

    @FXML
    private Label lblCreateAccount;

    Stage adminDashboard = CreateStage.createAdminStage();
    Stage memberDashboard = CreateStage.createMemberStage();
    Stage popUpStage = CreateStage.createPopUp();

    MemberManagementService memberManagementService = new MemberManagementServiceImpl();



    @FXML
    void lblCreateAccountOnAction(MouseEvent event) {
        try {
            popUpStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/create_account.fxml"))));
            popUpStage.centerOnScreen();
            popUpStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    void btnLoginOnAction(ActionEvent event) {
        String memberId = txtUserID.getText().substring(1);

        String role = checkRole();

        try {
            if (role == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Select your role!");
                alert.showAndWait();
                return;
            }
            if (role.equals("Admin") ) {
                adminDashboard.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/admin_dashboard.fxml"))));
                adminDashboard.show();

            } else if (role.equals("Member") ) {
                Member member = memberManagementService.searchMember(memberId);

                if (member.getPassword() == null) {
                    lblCreateAccount.setVisible(true);
                    return;
                } else {
                    lblCreateAccount.setVisible(false);
                }

                if (BCrypt.checkpw(txtPassword.getText(), member.getPassword())) {

                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/member_dashboard.fxml"));
                    Scene scene = new Scene(loader.load());
                    MemberDashboardFormController memberDB = loader.getController();
                    memberDB.setMember(member);

                    memberDashboard.setScene(scene);
                    memberDashboard.show();
                } else {

                    showAlert("Incorrect password!", Alert.AlertType.ERROR);
                }

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    private void showAlert(String message, Alert.AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle("Information");
        alert.setContentText(message);
        alert.showAndWait();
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

        lblCreateAccount.setVisible(false);

    }

}
