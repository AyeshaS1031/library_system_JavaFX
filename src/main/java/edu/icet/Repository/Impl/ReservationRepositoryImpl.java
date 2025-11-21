package edu.icet.Repository.Impl;

import edu.icet.Repository.ReservationRepository;
import edu.icet.db.DBConnection;
import edu.icet.model.Book;
import edu.icet.model.CartItem;
import edu.icet.model.RequestStatus;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservationRepositoryImpl implements ReservationRepository {
    @Override
    public List<Book> getRequest(int memberId) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT b.book_id, b.title, b.author, b.category, b.quantity, b.available_quantity  FROM reservation r JOIN book b ON r.book_id = b.book_id WHERE r.member_id = ?";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);

            preparedStatement.setObject(1,memberId);

            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                books.add(new Book(
                        resultSet.getInt("book_id"),
                        resultSet.getString("title"),
                        resultSet.getString("author"),
                        resultSet.getString("category"),
                        resultSet.getInt("quantity"),
                        resultSet.getInt("available_quantity")

                ));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return books;
    }

    @Override
    public boolean AddReservationRequest(CartItem reserveBook, int memberId) {
        String sql ="INSERT INTO reservation (member_id, book_id, reservation_date, status) VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);

            preparedStatement.setObject(1,memberId);
            preparedStatement.setObject(2,reserveBook.getBookId());
            preparedStatement.setObject(3, LocalDate.now());
            preparedStatement.setObject(4, RequestStatus.PENDING.name());

            return preparedStatement.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String getRequestStatus(int bookId, int memberId) {
        String sql = "SELECT status FROM reservation WHERE member_id = ? AND book_id = ?;";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);

            preparedStatement.setObject(1,memberId);
            preparedStatement.setObject(2,bookId);

            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            return resultSet.getString("status");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean searchRequestIfExist(CartItem reserveBook, int memberId) {
        String sql = "SELECT COUNT (*) FROM reservation WHERE member_id = ? AND book_id = ?;";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);

            preparedStatement.setObject(1,memberId);
            preparedStatement.setObject(2,reserveBook.getBookId());

            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            return resultSet.getInt(1)>0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
