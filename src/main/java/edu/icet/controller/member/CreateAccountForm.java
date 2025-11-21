package edu.icet.controller.member;

import edu.icet.Service.Impl.MemberManagementServiceImpl;
import edu.icet.Service.MemberManagementService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.mindrot.jbcrypt.BCrypt;



public class CreateAccountForm {

    @FXML
    private Button btnSubmit;

    @FXML
    private PasswordField txtConfirmPassword;

    @FXML
    private TextField txtMemberID;

    @FXML
    private PasswordField txtPassword;

    MemberManagementService memberService = new MemberManagementServiceImpl();


    @FXML
    void btnCreateAccOnAction(ActionEvent event) {
        String password = txtPassword.getText();
        String confirmPasword = txtConfirmPassword.getText();

        if (!password.equals(confirmPasword)) {
            showAlert("Passwords do not match!");
            return;
        }
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

        memberService.updateMemberPassword(txtMemberID.getText(), hashedPassword);

        showAlert("Account created successfully!");

    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setContentText(message);
        alert.showAndWait();
    }
}
