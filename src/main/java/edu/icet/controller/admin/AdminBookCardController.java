package edu.icet.controller.admin;

import com.beust.ah.A;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.jfoenix.controls.JFXButton;
import edu.icet.Service.BookManagementService;
import edu.icet.Service.Impl.BookManagementServiceImpl;
import edu.icet.Service.Impl.RentalManagementServiceImpl;
import edu.icet.Service.RentalManagementService;
import edu.icet.Stage.CreateStage;
import edu.icet.controller.member.BookCardController;
import edu.icet.model.Book;
import edu.icet.model.Rental;
import javafx.embed.swing.SwingFXUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class AdminBookCardController {

    @FXML
    private JFXButton btnIssueBook;

    @FXML
    private JFXButton btnRemoveBook;

    @FXML
    private JFXButton btnGenerateQR;

    @FXML
    private ImageView imgView;

    @FXML
    private Label lblAvailability;

    @FXML
    private Label lblBookAuthor;

    @FXML
    private Label lblBookTitle;

    @FXML
    private Label lblCategory;

    @FXML
    private Label lblBookId;

    Stage issueBook = CreateStage.createPopUp();

    BookManagementService bookManagementService = new BookManagementServiceImpl();
    RentalManagementService rentalManagementService = new RentalManagementServiceImpl();


    private Book book;
    private AdminManageBookFormController manageBookController;

    public void setBook(Book book) {
        this.book = book;


        lblBookId.setText(String.format("B%03d", book.getBookId()));
        lblBookTitle.setText(book.getTitle());
        lblBookAuthor.setText(book.getAuthor());
        lblAvailability.setText(checkAvailability(book));
        lblCategory.setText(book.getCategory());
    }

    private String checkAvailability(Book book) {
        if(book.getAvailableQty()>0){
            return book.getAvailableQty()+"/"+book.getQuantity();
        }else{
            lblAvailability.setStyle("-fx-text-fill: red;");
            btnIssueBook.setDisable(true);
            return "Not Available";
        }
    }


    @FXML
    void btnRemoveBookOnAction(ActionEvent event) {
        int bookId = book.getBookId();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this book?", ButtonType.YES, ButtonType.CANCEL);
        alert.setTitle("Confirm delete");
        Optional<ButtonType> buttonType = alert.showAndWait();

        if (buttonType.isPresent() && buttonType.get() == ButtonType.YES) {
            Boolean isActive = rentalManagementService.getBookRentalStatus(bookId);
            if (isActive){
                Alert error = new Alert(Alert.AlertType.ERROR);
                error.setContentText("Book cannot be removed. It's currently on rental!");
                error.showAndWait();
            }else {
                boolean isDeleted = bookManagementService.deleteBook(bookId);
                if (isDeleted) {
                    Alert error = new Alert(Alert.AlertType.INFORMATION);
                    error.setContentText("Book removed from library successfully!");
                    error.showAndWait();
                }
            }
        }
    }


    @FXML
    void btnIssueBookOnAction(ActionEvent event) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/admin_issue_book.fxml"));
        try {
            issueBook.setScene(new Scene(loader.load()));
            AdminIssueBookFormController cardController = loader.getController();
            cardController.setBook(book);

            cardController.setController(manageBookController);

            issueBook.centerOnScreen();
            issueBook.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnGenerateQROnAction(ActionEvent event) {
        if (book != null) {
            generateQRCode(book);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Qr code generated successfully!");
            alert.showAndWait();
        }
    }


    public boolean generateQRCode(Book book){
        String data = "Title: " + book.getTitle() + "\n"
                + "Author: " + book.getAuthor() + "\n"
                + "Category: " + book.getCategory();

        try {
            BitMatrix bitMatrix = new QRCodeWriter().encode(data, BarcodeFormat.QR_CODE, 200, 200);
            Image QR = SwingFXUtils.toFXImage(MatrixToImageWriter.toBufferedImage(bitMatrix), null);

            BookCardController.setQrCode(QR);
            return true;
        } catch (WriterException e) {
            throw new RuntimeException(e);
        }
    }

    public void setManageBookController(AdminManageBookFormController adminManageBookFormController) {
        this.manageBookController =adminManageBookFormController;
    }
}
