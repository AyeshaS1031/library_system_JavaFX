package edu.icet.controller.admin;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import edu.icet.Service.BookManagementService;
import edu.icet.Service.Impl.BookManagementServiceImpl;
import edu.icet.Service.Impl.MemberManagementServiceImpl;
import edu.icet.Service.Impl.RentalManagementServiceImpl;
import edu.icet.Service.MemberManagementService;
import edu.icet.Service.RentalManagementService;
import edu.icet.model.Book;
import edu.icet.model.Member;
import edu.icet.model.RentalStatus;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class AdminIssueBookFormController implements Initializable {

    @FXML
    private DatePicker DateDueDate;

    @FXML
    private JFXButton btnCancel;

    @FXML
    private JFXButton btnIssueBook;

    @FXML
    private JFXTextField txtBookTitle;

    @FXML
    private JFXTextField txtBookId;

    @FXML
    private JFXTextField txtMemberId;

    @FXML
    private JFXTextField txtMemberName;

    @FXML
    private Label lblRentalId;


    private Book book;


    MemberManagementService memberManagementService = new MemberManagementServiceImpl();
    BookManagementService bookManagementService = new BookManagementServiceImpl();
    RentalManagementService rentalManagementService=  new RentalManagementServiceImpl();

    AdminManageBookFormController manageBookFormController;

    public void setManageBookFormController(AdminManageBookFormController manageBookFormController) {
        this.manageBookFormController = manageBookFormController;
    }
    private AdminDashboardFormController adminDashboardController;

    public void setDashboardController(AdminDashboardFormController adminDashboardController) {
        this.adminDashboardController = adminDashboardController;
    }

    @FXML
    void btnCancelOnAction(ActionEvent event) {
        Stage stage  = (Stage) btnCancel.getScene().getWindow();
        stage.close();
    }

    @FXML
    void btnIssueBookOnAction(ActionEvent event) {
        LocalDate issueDate = LocalDate.now();
        int memberID = Integer.parseInt(txtMemberId.getText().substring(1));
        int bookID = Integer.parseInt(txtBookId.getText().substring(1));


        if(txtMemberId.getText()!= null && txtBookId.getText()!= null ) {
            boolean ifBookalreadyRented = rentalManagementService.isBookRentedByMember(String.valueOf(bookID), String.valueOf(memberID));
            if (!ifBookalreadyRented) {
                boolean isAdded = rentalManagementService.addRentalRecord(memberID, bookID, DateDueDate.getValue(), issueDate, RentalStatus.ACTIVE);
                if (isAdded) {
                    boolean isUpdated = bookManagementService.updateAvailableQuantity(bookID);
                    if (isUpdated) {
                        if (manageBookFormController != null) {
                            manageBookFormController.loadBooks();
                        }
                        if (adminDashboardController != null) {
                            adminDashboardController.loadDashboard();
                        }
                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setContentText("Issued a book successfully!");
                        alert.showAndWait();
                    } else {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setContentText("Something went wrong, try again!!");
                        alert.showAndWait();
                    }
                }
            }else{
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Rental blocked: Member has not returned their previous copy of this book");
                alert.showAndWait();
            }
        }

    }

    @FXML
    void txtBookIdOnAction(ActionEvent event) {
        int bookId = Integer.parseInt(txtBookId.getText().substring(1));
        if(book != null) {
            txtBookTitle.setText(book.getTitle());
        }else{
            Book returnbook = bookManagementService.searchBookById(bookId);
            txtBookTitle.setText(returnbook.getTitle());
        }
    }

    @FXML
    void txtMemberIdOnAction(ActionEvent event) {
        int memberId = Integer.parseInt(txtMemberId.getText().substring(1));
        Member member = memberManagementService.searchMember(String.valueOf(memberId));
        if(member==null){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("This member is not registered yet");
            alert.showAndWait();
        }
        txtMemberName.setText(member.getName());
    }

    public void setBook(Book book) {
        this.book = book;
        txtBookId.setText(String.format("B%03d", book.getBookId()));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        int rental_id=rentalManagementService.generateNextRentalId();
        rental_id++;
        lblRentalId.setText(String.format("R%03d", rental_id));
    }



}
