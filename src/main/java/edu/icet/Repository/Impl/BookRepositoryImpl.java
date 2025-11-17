package edu.icet.Repository.Impl;

import edu.icet.Repository.BookRepository;
import edu.icet.db.DBConnection;
import edu.icet.model.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookRepositoryImpl implements BookRepository {
    @Override
    public  List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM book;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                books.add(new Book(
                        resultSet.getInt("book_id"),
                        resultSet.getString("title"),
                        resultSet.getString("author"),
                        resultSet.getString("category"),
                        resultSet.getInt("quantity"),
                        resultSet.getInt("available_quantity")
                ));
            }
            return books;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Book getBookById(int bookId) {
        try {
            Connection connection= DBConnection.getInstance().getConnection();
            PreparedStatement pstm = connection.prepareStatement("SELECT * FROM book WHERE book_id=?");
            pstm.setObject(1,bookId);
            ResultSet resultSet = pstm.executeQuery();
            resultSet.next();
            return new Book(resultSet.getInt("book_id"),
                    resultSet.getString("title"),
                    resultSet.getString("author"),
                    resultSet.getString("category"),
                    resultSet.getInt("quantity"),
                    resultSet.getInt("available_quantity")
                    );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Book getBookByTitle(String title) {
        try {
            Connection connection= DBConnection.getInstance().getConnection();
            PreparedStatement pstm = connection.prepareStatement("SELECT * FROM book WHERE title=?");
            pstm.setObject(1,title);
            ResultSet resultSet = pstm.executeQuery();
            resultSet.next();
            return new Book(resultSet.getInt("book_id"),
                    resultSet.getString("title"),
                    resultSet.getString("author"),
                    resultSet.getString("category"),
                    resultSet.getInt("quantity"),
                    resultSet.getInt("available_quantity")
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Book getBookByCategory(String category) {
        try {
            Connection connection= DBConnection.getInstance().getConnection();
            PreparedStatement pstm = connection.prepareStatement("SELECT * FROM book WHERE category=?");
            pstm.setObject(1,category);
            ResultSet resultSet = pstm.executeQuery();
            resultSet.next();
            return new Book(resultSet.getInt("book_id"),
                    resultSet.getString("title"),
                    resultSet.getString("author"),
                    resultSet.getString("category"),
                    resultSet.getInt("quantity"),
                    resultSet.getInt("available_quantity")
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteBook(int bookId) {
        try {
            PreparedStatement pstm = DBConnection.getInstance().getConnection().prepareStatement("DELETE FROM book WHERE book_id=?;");
            pstm.setObject(1,bookId);
            return pstm.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean updateAvailableQty(int bookID) {
        String sql = "UPDATE book SET available_quantity = available_quantity - 1 WHERE book_id = ?;";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);
            preparedStatement.setObject(1,bookID);
            return preparedStatement.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Boolean addBook(String title, String author, String category, String qty) {
        String sql = "INSERT INTO book(title,author,category,quantity,available_quantity) VALUES (?,?,?,?,?);";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);
            preparedStatement.setObject(1,title);
            preparedStatement.setObject(2,author);
            preparedStatement.setObject(3,category);
            preparedStatement.setObject(4,qty);
            preparedStatement.setObject(5,qty);
            return preparedStatement.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getLastBookId() {
        String sql = "SELECT book_id FROM book ORDER BY book_id DESC LIMIT 1";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            return resultSet.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
