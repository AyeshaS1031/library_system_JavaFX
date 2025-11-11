package edu.icet.controller;

import com.jfoenix.controls.JFXButton;
import edu.icet.model.Book;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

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

    }

    @FXML
    void btnViewDetailsOnAction(ActionEvent event) {

    }

}
