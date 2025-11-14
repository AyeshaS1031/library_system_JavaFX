package edu.icet.controller.member;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import edu.icet.Service.BookManagementService;
import edu.icet.Service.Impl.BookManagementServiceImpl;
import edu.icet.Stage.CreateStage;
import edu.icet.model.Book;
import edu.icet.model.CartItem;
import edu.icet.model.Member;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class BrowseBookFormController implements Initializable {

    @FXML
    private JFXButton btnCart;

    @FXML
    private JFXButton btnLogOut;

    @FXML
    private JFXButton btnMemberDashboard;

    @FXML
    private JFXButton btnMyProfile;

    @FXML
    private JFXButton btnMyRentals;

    @FXML
    private JFXButton btnNotification;

    @FXML
    private JFXComboBox<?> cmboCategory;

    @FXML
    private GridPane gridPaneBook;

    @FXML
    private Label lblCartCount;

    @FXML
    private JFXTextField txtSearchField;
    Stage memberDashboard = CreateStage.createMemberDashboard();
    Stage memberCart = CreateStage.createMemberCart();

    List<CartItem> cartItems = new ArrayList<>();

    BookManagementService bookManagementService = new BookManagementServiceImpl();

    public void addCartItems(CartItem cartItem) {
        if (cartItems.size() >= 3) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Cart Limit Reached");
            alert.setContentText("you can only add upto 3 books!");
            return;
        }
        for (CartItem item : cartItems) {
            if (item.getBookId() == cartItem.getBookId()) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText("This book is already added to cart!");
                return;
            }
        }
        cartItems.add(cartItem);
        lblCartCount.setText(String.valueOf(cartItems.size()));
        System.out.println(cartItems.toString());
    }


    @FXML
    void btnCartOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/member_cart.fxml"));
            memberCart.setScene(new Scene(loader.load()));
            MemberCartFormController controller=loader.getController();
            controller.setCartAndMember(cartItems,member);
            memberCart.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnLogOutOnAction(ActionEvent event) {

    }

    @FXML
    void btnMemberDashboardOnAction(ActionEvent event) {
        try {
            FXMLLoader loader=new FXMLLoader(getClass().getResource("/view/Member_dashboard.fxml"));
            memberDashboard.setScene(new Scene(loader.load()));
            MemberDashboardFormController controller =loader.getController();
            controller.setMember(member);
            memberDashboard.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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

    @FXML
    void txtSearchFieldOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
       displayBooks();
    }
    private void displayBooks(){
        List<Book> books = bookManagementService.getAllBooks();
        int column = 0;
        int row = 0;

        gridPaneBook.setHgap(20);
        gridPaneBook.setVgap(20);
        gridPaneBook.setPadding(new Insets(10));

        for (Book book : books) {

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/book_card.fxml"));
                AnchorPane card = loader.load();

                BookCardController bookCardController = loader.getController();
                bookCardController.setBook(book);

                bookCardController.setBrowseBookController(this);
                System.out.println(this);

                gridPaneBook.add(card, column, row);

                column++;
                if (column == 4) {
                    column = 0;
                    row++;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    Member member;

    public void setMember(Member loggedInMember) {
        this.member=loggedInMember;
    }
}
