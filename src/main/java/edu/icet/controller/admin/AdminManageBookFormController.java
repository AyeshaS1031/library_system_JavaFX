package edu.icet.controller.admin;

import com.beust.ah.A;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import edu.icet.Service.BookManagementService;
import edu.icet.Service.Impl.BookManagementServiceImpl;
import edu.icet.controller.member.BookCardController;
import edu.icet.model.Book;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class AdminManageBookFormController implements Initializable {

    @FXML
    private JFXButton btnAddBook;

    @FXML
    private JFXButton btnAdminDashboard;

    @FXML
    private JFXButton btnIssueBooks;

    @FXML
    private JFXButton btnLogout;

    @FXML
    private JFXButton btnManageMembers;

    @FXML
    private JFXButton btnRecords;

    @FXML
    private JFXButton btnReports;

    @FXML
    private JFXButton btnRequests;

    @FXML
    private JFXButton btnReturnBooks;

    @FXML
    private JFXButton btnSettings;

    @FXML
    private GridPane gridPaneBook;

    @FXML
    private JFXTextField txtSearchBook;

    BookManagementService bookManagementService = new BookManagementServiceImpl();

    @FXML
    void btnAddBookOnAction(ActionEvent event) {

    }

    @FXML
    void btnAdminDashboardOnAction(ActionEvent event) {

    }

    @FXML
    void btnIssueBooksOnAction(ActionEvent event) {

    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) {

    }

    @FXML
    void btnManageMembersOnAction(ActionEvent event) {

    }

    @FXML
    void btnRecordsOnAction(ActionEvent event) {

    }

    @FXML
    void btnReportsOnAction(ActionEvent event) {

    }

    @FXML
    void btnRequestsOnAction(ActionEvent event) {

    }

    @FXML
    void btnReturnBooksOnAction(ActionEvent event) {

    }

    @FXML
    void btnSettingsOnAction(ActionEvent event) {

    }

    @FXML
    void txtSearchBookOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        List<Book> bookList = bookManagementService.getAllBooks();
        displayBooks(bookList);
    }

    private void displayBooks(List<Book> bookList) {
        gridPaneBook.getChildren().clear();

        int column = 0;
        int row = 0;

        gridPaneBook.setHgap(20);
        gridPaneBook.setVgap(20);
        gridPaneBook.setPadding(new Insets(10));

        for (Book book : bookList) {

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/admin_book_card.fxml"));
                AnchorPane card = loader.load();

                AdminBookCardController bookCardController = loader.getController();
                bookCardController.setBook(book);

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
}
