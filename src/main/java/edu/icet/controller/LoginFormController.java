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
    private Button btnLogin;

    @FXML
    private ComboBox<?> cmboRole;

    @FXML
    private TextField txtMemberID;

    @FXML
    private TextField txtPassword;

    Stage adminDashboard = CreateStage.createAdminDashboard();
    Stage memberDashboard = CreateStage.createMemberDashboard();

    MemberManagementService memberManagementService = new MemberManagementServiceImpl();



    @FXML
    void btnLoginOnAction(ActionEvent event) {
        String role = checkRole();

        if (role == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Select your role!");
            alert.showAndWait();
            return;
        }
        try {
            if (role.equals("Admin") ) {

                adminDashboard.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/admin_dashboard.fxml"))));
                adminDashboard.show();

            } else if (role.equals("Member") ) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/member_dashboard.fxml"));
                Scene scene = new Scene(loader.load());
                MemberDashboardFormController memberDB = loader.getController();

                Member member = memberManagementService.searchMember(txtMemberID.getText());
                memberDB.setMember(member);

                memberDashboard.setScene(scene);
                memberDashboard.show();

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
    public String checkRole(){ //add hashed password and memberID checking later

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
    }
}
