package edu.icet.Service.Impl;

import edu.icet.Repository.BookRepository;
import edu.icet.Repository.Impl.BookRepositoryImpl;
import edu.icet.Service.BookManagementService;
import edu.icet.model.Book;

import java.util.ArrayList;
import java.util.List;

public class BookManagementServiceImpl implements BookManagementService {

    BookRepository bookRepository = new BookRepositoryImpl();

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
    public Book searchBookByCategory(String category) {
        return bookRepository.getBookByCategory(category);
    }
}
