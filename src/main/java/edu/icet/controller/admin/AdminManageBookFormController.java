package edu.icet.controller.admin;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import edu.icet.Service.BookManagementService;
import edu.icet.Service.Impl.BookManagementServiceImpl;
import edu.icet.Stage.CreateStage;
import edu.icet.controller.member.BookCardController;
import edu.icet.model.Book;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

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

    Stage adminStage = CreateStage.createAdminStage();
    Stage popUpStage= CreateStage.createPopUp();

    BookManagementService bookManagementService = new BookManagementServiceImpl();

    @FXML
    void btnAddBookOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/admin_addbbook.fxml"));
            popUpStage.setScene(new Scene(loader.load()));

            AdminAddBookFormController controller = loader.getController();
            controller.setController(this);

            popUpStage.centerOnScreen();
            popUpStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnAdminDashboardOnAction(ActionEvent event) {
        try {
            adminStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/admin_dashboard.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        adminStage.show();

    }

    @FXML
    void btnIssueBooksOnAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/admin_issue_book.fxml"));
            popUpStage.setScene(new Scene(loader.load()));

            AdminIssueBookFormController controller = loader.getController();
            controller.setManageBookFormController(this);

            popUpStage.centerOnScreen();
            popUpStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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
        Book book =bookManagementService.searchBookByTitle(txtSearchBook.getText());
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/admin_book_card.fxml"));
            AnchorPane card = loader.load();

            BookCardController bookCardController = loader.getController();
            bookCardController.setBook(book);
            gridPaneBook.getChildren().clear();
            gridPaneBook.add(card,0,0);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadBooks();
    }

    public void loadBooks() {
        List<Book> bookList = bookManagementService.getAllBooks();
        gridPaneBook.getChildren().clear();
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
                bookCardController.setManageBookController(this);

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
