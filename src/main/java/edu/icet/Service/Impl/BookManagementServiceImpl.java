package edu.icet.Service.Impl;

import edu.icet.Repository.BookRepository;
import edu.icet.Repository.Impl.BookRepositoryImpl;
import edu.icet.Service.BookManagementService;
import edu.icet.model.Book;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;

public class BookManagementServiceImpl implements BookManagementService {

    BookRepository bookRepository = new BookRepositoryImpl();
    ObservableList<Book> booksByCategory= FXCollections.observableArrayList();

    @Override
    public List<Book> getAllBooks() {

        return  bookRepository.getAllBooks();
    }

    @Override
    public Book searchBookById(int bookId) {
        return bookRepository.getBookById(bookId);
    }

    @Override
    public Book searchBookByTitle(String title) {
        return bookRepository.getBookByTitle(title);
    }

    @Override
    public List<Book> searchBookByCategory(String category) {
        booksByCategory.add(bookRepository.getBookByCategory(category));
        return booksByCategory;
    }

    @Override
    public int getTotalBookCount() {
        List<Book> allBooks = bookRepository.getAllBooks();
        return allBooks.size();
    }

    @Override
    public void deleteBook(int bookId) {
        bookRepository.deleteBook(bookId);
    }

    @Override
    public boolean updateAvailableQuantity(int bookID) {
        return bookRepository.updateAvailableQty(bookID);
    }
}
