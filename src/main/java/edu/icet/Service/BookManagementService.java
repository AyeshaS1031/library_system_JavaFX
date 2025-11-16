package edu.icet.Service;

import edu.icet.model.Book;

import java.util.List;

public interface BookManagementService {
    List<Book> getAllBooks();

    Book searchBookById(int bookId);

    Book searchBookByTitle(String text);

    List <Book> searchBookByCategory(String category);

    int getTotalBookCount();

    void deleteBook(int bookId);

    boolean updateAvailableQuantity(int bookID);
}
