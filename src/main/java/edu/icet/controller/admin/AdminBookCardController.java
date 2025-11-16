package edu.icet.controller.admin;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.jfoenix.controls.JFXButton;
import edu.icet.Service.BookManagementService;
import edu.icet.Service.Impl.BookManagementServiceImpl;
import edu.icet.Stage.CreateStage;
import edu.icet.controller.member.BookCardController;
import edu.icet.model.Book;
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
import java.util.Optional;

public class AdminBookCardController {

    @FXML
    private JFXButton btnIssueBook;

    @FXML
    private JFXButton btnRemoveBook;

    @FXML
    private JFXButton btnViewDetails;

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

    Stage issueBook = CreateStage.createPopUp();

    BookManagementService bookManagementService = new BookManagementServiceImpl();


    private Book book;

    public void setBook(Book book) {
        this.book = book;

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
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this book?", ButtonType.YES, ButtonType.CANCEL);
        alert.setTitle("Confirm delete");
        Optional<ButtonType> buttonType = alert.showAndWait();

        if (buttonType.isPresent() && buttonType.get() == ButtonType.YES) {
            bookManagementService.deleteBook(book.getBookId());
        }
    }


    @FXML
    void btnIssueBookOnAction(ActionEvent event) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/admin_issue_book.fxml"));
        try {
            issueBook.setScene(new Scene(loader.load()));
            AdminIssueBookFormController controller = loader.getController();
            controller.setBook(book);
            issueBook.centerOnScreen();
            issueBook.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnViewDetailsOnAction(ActionEvent event) {
        if (book != null){
            generateQRCode(book);
        }else{
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("No QR is assigned to this book");
            alert.showAndWait();
        }
    }


    public void generateQRCode(Book book){
        String data = "Title: " + book.getTitle() + "\n"
                + "Author: " + book.getAuthor() + "\n"
                + "Category: " + book.getCategory();

        try {
            BitMatrix bitMatrix = new QRCodeWriter().encode(data, BarcodeFormat.QR_CODE, 200, 200);

            Image QR = SwingFXUtils.toFXImage(MatrixToImageWriter.toBufferedImage(bitMatrix), null);
            VBox vBox = new VBox(new ImageView(QR));
            vBox.setAlignment(Pos.CENTER);

            Stage qrStage = new Stage();
            qrStage.setScene(new Scene(vBox, 400, 400));
            qrStage.show();
            qrStage.setTitle("QR Code - " + book.getTitle());
            qrStage.setResizable(false);

            BookCardController.setQrCode(QR);
        } catch (WriterException e) {
            throw new RuntimeException(e);
        }
    }
}
