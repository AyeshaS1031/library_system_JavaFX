package edu.icet.Repository;

import edu.icet.model.Book;

import java.util.List;

public interface BookRepository {

    List<Book> getAllBooks();

    Book getBookById(int bookId);

    Book getBookByTitle(String title);

    Book getBookByCategory(String category);

    void deleteBook(int bookId);

    boolean updateAvailableQty(int bookID);
}
