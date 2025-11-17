package edu.icet.controller.admin;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import edu.icet.Service.BookManagementService;
import edu.icet.Service.Impl.BookManagementServiceImpl;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class AdminAddBookFormController implements Initializable {

    @FXML
    private JFXButton btnAddBook;

    @FXML
    private Label lblBookID;

    @FXML
    private JFXButton btnCancel;

    @FXML
    private JFXTextField txtAuthor;

    @FXML
    private JFXTextField txtCategory;

    @FXML
    private JFXTextField txtQty;

    @FXML
    private JFXTextField txtTitle;

    BookManagementService bookManagementService = new BookManagementServiceImpl();

    AdminManageBookFormController controller;

    public void setController(AdminManageBookFormController controller) {
        this.controller = controller;
    }

    @FXML
    void btnAddBookOnActon(ActionEvent event) {
        btnAddBook.setDisable(true);
        if(txtTitle.getText()!= null && txtAuthor.getText()!= null && txtCategory.getText()!= null && txtQty.getText()!= null){
            btnAddBook.setDisable(false);
            Boolean isAdded= bookManagementService.addBook(txtTitle.getText(),txtAuthor.getText(),txtCategory.getText(),txtQty.getText());
            if (isAdded){
                controller.loadBooks();

                Stage stage = (Stage) btnAddBook.getScene().getWindow();
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("A new book added to the library successfully!");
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
        int bookId = bookManagementService.getLastBookId();
        bookId++;
        lblBookID.setText(String.format("B%03d", bookId));
    }

}
