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
import edu.icet.model.Rental;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReturnBookFormController {

    @FXML
    private JFXButton btnCancel;

    @FXML
    private JFXButton btnConFirmPayment;

    @FXML
    private JFXButton btnConfirmReturn;

    @FXML
    private JFXButton btnGenerateReceipt;

    @FXML
    private DatePicker dateDueDate;

    @FXML
    private DatePicker dateIssueDate;

    @FXML
    private DatePicker dateReturnDate;

    @FXML
    private Label lblFine;

    @FXML
    private JFXTextField txtBookId;

    @FXML
    private JFXTextField txtBookTitle;

    @FXML
    private JFXTextField txtMemberId;

    @FXML
    private JFXTextField txtMemberName;

    MemberManagementService memberManagementService = new MemberManagementServiceImpl();
    BookManagementService bookManagementService = new BookManagementServiceImpl();
    RentalManagementService rentalManagementService=  new RentalManagementServiceImpl();

    private AdminDashboardFormController adminDashboardController;
    public void setDashboardController(AdminDashboardFormController adminDashboardController) {
        this.adminDashboardController = adminDashboardController;
    }

    @FXML
    void btnCancelOnAction(ActionEvent event) {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        stage.close();
    }

    @FXML
    void btnConFirmPaymentOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Fine has been paid successfully!y");
        alert.showAndWait();
    }

    @FXML
    void btnConfirmReturnOnAction(ActionEvent event) {
        int memberId = Integer.parseInt(txtMemberId.getText().substring(1));
        int bookId = Integer.parseInt(txtBookId.getText().substring(1));

        if (txtMemberId.getText()!= null && txtMemberName.getText()!= null && txtBookId.getText()!= null && txtBookId.getText()!= null){
            boolean isUpdated = rentalManagementService.updateRentalRecord(String.valueOf(memberId), String.valueOf(bookId),LocalDate.now(),calculateFine(LocalDate.now(),dateDueDate.getValue()));
            if (isUpdated){
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("Return completed successfully");
                alert.showAndWait();

                adminDashboardController.loadDashboard();

                Stage stage = (Stage) btnConfirmReturn.getScene().getWindow();
                stage.close();

            }else{
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Something went wrong. try again!");
                alert.showAndWait();
            }
        }
    }

    @FXML
    void btnGenerateReceiptOnAction(ActionEvent event) {

    }

    @FXML
    void txtBookIdOnAction(ActionEvent event) {
        int memberId = Integer.parseInt(txtMemberId.getText().substring(1));
        int bookId = Integer.parseInt(txtBookId.getText().substring(1));
        boolean isRented = rentalManagementService.isBookRentedByMember(String.valueOf(bookId), String.valueOf(memberId));
        if (isRented){
            Book book = bookManagementService.searchBookById(bookId);
            txtBookTitle.setText(book.getTitle());
            setDates(String.valueOf(memberId), String.valueOf(bookId));
        }else{
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("This book is not rented by the selected member");
            alert.showAndWait();
        }
    }

    private void setDates(String MemberId, String bookId) {
        Rental rentalDetail = rentalManagementService.getRentalById(MemberId,bookId);
        LocalDate today = LocalDate.now();
        dateDueDate.setValue(rentalDetail.getDueDate());
        dateIssueDate.setValue(rentalDetail.getIssueDate());
        dateReturnDate.setValue(today);

        lblFine.setText(calculateFine(today,rentalDetail.getDueDate()));

    }

    private String calculateFine(LocalDate today, LocalDate dueDate) {
        if (today.isAfter(dueDate)){
            long days = ChronoUnit.DAYS.between(dueDate, today);
            double fine = days * 10.0;
            return String.valueOf(fine);
        }
        return "0.0";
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

}
