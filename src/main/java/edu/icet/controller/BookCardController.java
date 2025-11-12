package edu.icet.controller;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.jfoenix.controls.JFXButton;
import edu.icet.model.Book;
import edu.icet.model.CartItem;
import javafx.embed.swing.SwingFXUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class BookCardController {

    @FXML
    private JFXButton btnAddToCart;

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

    BrowseBookFormController browseBookFormController;



    List<CartItem> cartItems = new ArrayList<>();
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
            return "Available";
        }else{
            lblAvailability.setStyle("-fx-text-fill: red;");
            return "Not Available";
        }
    }


    @FXML
    void btnAddToCartOnAction(ActionEvent event) {
        cartItems.add(new CartItem(book.getBookId()));
        browseBookFormController.addCartItems(cartItems);
    }

    @FXML
    void btnViewDetailsOnAction(ActionEvent event) {
        if (book != null){
            generateQRCode(book);
        }else{
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("No QR is assigned to this bbook");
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
        } catch (WriterException e) {
            throw new RuntimeException(e);
        }
    }

    public void setBrowseBookController(BrowseBookFormController browseBookFormController) {
        this.browseBookFormController=browseBookFormController;
    }
}
