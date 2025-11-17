package edu.icet.controller.admin;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import edu.icet.Service.Impl.MemberManagementServiceImpl;
import edu.icet.Service.MemberManagementService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class AddMemberFormController implements Initializable {

    @FXML
    private JFXButton btnAddMember;

    @FXML
    private JFXButton btnCancel;


    @FXML
    private DatePicker dateMembershipDate;

    @FXML
    private Label lblMemberId;

    @FXML
    private JFXTextField txtCity;

    @FXML
    private JFXTextField txtEmail;

    @FXML
    private JFXTextField txtName;

    @FXML
    private JFXTextField txtPhone;

    @FXML
    private JFXTextField txtState;

    @FXML
    private JFXTextField txtStreetAddress;

    MemberManagementService memberManagementService= new MemberManagementServiceImpl();


    @FXML
    void btnAddMemberOnActon(ActionEvent event) {
        LocalDate expiryDate = dateMembershipDate.getValue().plusYears(1);

        if(txtName.getText()!= null && txtEmail.getText()!= null && txtPhone.getText()!= null && txtStreetAddress.getText()!= null && txtCity.getText()!= null && txtState.getText()!= null && dateMembershipDate.getValue()!= null){
            String address= txtStreetAddress.getText()+", "+txtCity.getText()+", "+txtState.getText();


            Boolean isAdded= memberManagementService.addMember(txtName.getText(),txtEmail.getText(),txtPhone.getText(),address,dateMembershipDate.getValue(),expiryDate);
            if (isAdded){
                manageMembersController.loadTable();

                Stage stage = (Stage) btnAddMember.getScene().getWindow();
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("A new member added to the library successfully!");
                alert.showAndWait();
                stage.close();
            }
        }
    }

    @FXML
    void btnCancelOnActon(ActionEvent event) {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        stage.close();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        int memberId = memberManagementService.getLastMemberID();
        memberId++;
        lblMemberId.setText(String.format("M%03d", memberId));
    }
    private AdminManageMembersController manageMembersController;

    public void setManageMemberFormController(AdminManageMembersController adminManageMembersController) {
        this.manageMembersController = adminManageMembersController;
    }
}
