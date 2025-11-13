package edu.icet.controller;

import com.jfoenix.controls.JFXButton;
import edu.icet.Service.BookManagementService;
import edu.icet.Service.Impl.BookManagementServiceImpl;
import edu.icet.model.Book;
import edu.icet.model.CartItem;
import edu.icet.model.Member;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.util.List;


public class MemberCartFormController {

    @FXML
    private JFXButton btnBrowseBook;

    @FXML
    private JFXButton btnCart;

    @FXML
    private JFXButton btnLogOut;

    @FXML
    private JFXButton btnMyProfile;

    @FXML
    private JFXButton btnMyRentals;

    @FXML
    private JFXButton btnNotification;

    BookManagementService bookManagementService= new BookManagementServiceImpl();

    @FXML
    private VBox vBoxCartItems;

    List<CartItem> booksInCart;
    Member member;


    public void setCartAndMember(List<CartItem> cartItems, Member member) {
        this.booksInCart=cartItems;
        this.member=member;
        loadCart(booksInCart);
    }

    private void loadCart(List<CartItem> booksInCart) {
        for(CartItem book: booksInCart){
            Book addedBook = bookManagementService.searchBookById(book.getBookId());
            AnchorPane card = createCartCard(addedBook);
            vBoxCartItems.getChildren().add(card);
        }
    }

    private AnchorPane createCartCard(Book addedbook) {
        AnchorPane card = new AnchorPane();
        card.setPrefSize(300, 120);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #cccccc; -fx-padding: 10;");

        Label title = new Label(addedbook.getTitle());
        title.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
        title.setLayoutX(20);
        title.setLayoutY(20);

        Label author = new Label( addedbook.getAuthor());
        author.setStyle("-fx-font-size: 12px; -fx-font-style: italic;");
        author.setLayoutX(20);
        author.setLayoutY(50);

        Label category = new Label(addedbook.getCategory());
        category.setLayoutX(280);
        category.setLayoutY(20);
        category.setStyle("-fx-background-color: #74da8f; -fx-background-radius: 5; -fx-font-weight: bold;");

        card.getChildren().addAll(title, author, category);


        return card;
    }

    @FXML
    void btnBrowseBookOnAction(ActionEvent event) {

    }

    @FXML
    void btnCartOnAction(ActionEvent event) {

    }

    @FXML
    void btnLogOutOnAction(ActionEvent event) {

    }

    @FXML
    void btnMyProfileOnAction(ActionEvent event) {

    }

    @FXML
    void btnMyRentalsOnAction(ActionEvent event) {

    }

    @FXML
    void btnNotificationOnAction(ActionEvent event) {

    }


}
