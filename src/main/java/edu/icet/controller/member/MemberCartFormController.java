package edu.icet.controller.member;

import com.jfoenix.controls.JFXButton;
import edu.icet.Service.BookManagementService;
import edu.icet.Service.Impl.BookManagementServiceImpl;
import edu.icet.Service.Impl.RequestManagementServiceImpl;
import edu.icet.Service.RequestManagementService;
import edu.icet.Stage.CreateStage;
import edu.icet.model.Book;
import edu.icet.model.CartItem;
import edu.icet.model.Member;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;


public class MemberCartFormController {

    @FXML
    private JFXButton btnMemberDashboard;

    @FXML
    private JFXButton btnBrowseBook;

    @FXML
    private JFXButton btnLogOut;

    @FXML
    private JFXButton btnMyProfile;

    @FXML
    private JFXButton btnMyRentals;

    @FXML
    private JFXButton btnNotification;

    @FXML
    private JFXButton btnConfirmRequest;

    @FXML
    private JFXButton btnCancelRequest;

    @FXML
    private VBox vBoxReservations;

    @FXML
    private VBox vBoxCartItems;

    BookManagementService bookManagementService= new BookManagementServiceImpl();
    RequestManagementService requestManagementService= new RequestManagementServiceImpl();

    Stage memberStage = CreateStage.createMemberStage();

    private CartItem resevedBook;

    private List<CartItem> booksInCart;
    private  Member member;

    public void setCart(List<CartItem> cartItems) {
        this.booksInCart=cartItems;
        if(booksInCart==null){
            Label label = new Label("Empty cart");
            vBoxCartItems.getChildren().add(label);
            btnConfirmRequest.setDisable(true);
        } else {
            loadCart(booksInCart);
        }
    }


    public void setMember( Member member) {
        this.member=member;
        displayExistingReservation(member.getMemberId());
    }

    private void displayExistingReservation(int memberId) {
        List<Book> reserveRequest = requestManagementService.getExistingResRequest(memberId);
        for(Book book: reserveRequest){
            AnchorPane card = createReservationCard(book);
            vBoxReservations.getChildren().add(card);
        }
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
    void btnCancelRequestOnAction(ActionEvent event) {

    }

    @FXML
    void btnConfirmRequestOnAction(ActionEvent event) {
        for(CartItem reserveBook: booksInCart) {
            boolean ifReservationExist = requestManagementService.searchResRequestIfExist(reserveBook, member.getMemberId());
            if(!ifReservationExist){
            boolean isRequested= requestManagementService.addReservationRequest(reserveBook, member.getMemberId());
            if(isRequested) {
                setReservation(reserveBook);
                vBoxCartItems.getChildren().clear();
            }
            }
        }
        booksInCart.clear();
    }

    private void setReservation(CartItem reserveBook) {
        this.resevedBook=reserveBook;
        displayReservation(resevedBook);
    }

    private void displayReservation(CartItem reservedBook) {
        vBoxCartItems.getChildren().clear();
        Book book = bookManagementService.searchBookById(reservedBook.getBookId());
        AnchorPane card = createReservationCard(book);
        vBoxReservations.getChildren().add(card);
    }

    private AnchorPane createReservationCard(Book book) {
        AnchorPane card = new AnchorPane();
        card.setPrefSize(300, 120);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-color: #cccccc; -fx-padding: 10;");

        Label title = new Label(book.getTitle());
        title.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
        title.setLayoutX(20);
        title.setLayoutY(20);

        Label author = new Label( book.getAuthor());
        author.setStyle("-fx-font-size: 12px; -fx-font-style: italic;");
        author.setLayoutX(20);
        author.setLayoutY(50);

        Label category = new Label(book.getCategory());
        category.setLayoutX(280);
        category.setLayoutY(20);
        category.setStyle("-fx-background-color: #74da8f; -fx-background-radius: 5; -fx-font-weight: bold;");

        Label requestStatus = new Label(requestManagementService.getResRequestStatus(book.getBookId(),member.getMemberId()));
        requestStatus.setLayoutX(280);
        requestStatus.setLayoutY(50);
        requestStatus.setStyle("-fx-background-color: #da6a6a; -fx-background-radius: 5; -fx-font-weight: bold;");

        card.getChildren().addAll(title, author, category,requestStatus);
        return card;
    }
    @FXML
    void btnMemberDashboardOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/member_dashboard.fxml"));
            memberStage.setScene(new Scene(loader.load()));
            MemberDashboardFormController controller = loader.getController();
            controller.setMember(member);
            controller.setCart(booksInCart);
            memberStage.show();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @FXML
    void btnBrowseBookOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/member_browse_book.fxml"));
            memberStage.setScene(new Scene(loader.load()));
            BrowseBookFormController controller = loader.getController();
            controller.setMember(member);
            memberStage.show();




        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnLogOutOnAction(ActionEvent event) {

    }



    @FXML
    void btnMyProfileOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/member_profile.fxml"));
            memberStage.setScene(new Scene(loader.load()));
            MyProfileFormController controller = loader.getController();
            controller.setMember(member);
            memberStage.show();


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnMyRentalsOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/member_rentals.fxml"));
            memberStage.setScene(new Scene(loader.load()));
            MemberRentalsFormController controller = loader.getController();
            controller.setMember(member);
            controller.setCart(booksInCart);
            memberStage.show();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    void btnNotificationOnAction(ActionEvent event) {

    }

}
