package edu.icet.Repository.Impl;

import com.mysql.cj.protocol.Resultset;
import edu.icet.Repository.RequestRepository;
import edu.icet.db.DBConnection;
import edu.icet.model.*;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RequestRepositoryImpl implements RequestRepository {
    @Override
    public List<Book> getExistingResRequest(int memberId) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT b.book_id, b.title, b.author, b.category, b.quantity, b.available_quantity  FROM reservation_request r JOIN book b ON r.book_id = b.book_id WHERE r.member_id = ?";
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
    public boolean addReservationRequest(CartItem reserveBook, int memberId) {
        String sql ="INSERT INTO reservation_request (member_id, book_id, reservation_date, status) VALUES (?, ?, ?, ?)";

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
    public String getResRequestStatus(int bookId, int memberId) {
        String sql = "SELECT status FROM reservation_request WHERE member_id = ? AND book_id = ?;";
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
    public boolean searchResRequestIfExist(CartItem reserveBook, int memberId) {
        String sql = "SELECT COUNT (*) FROM reservation_request WHERE member_id = ? AND book_id = ?;";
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

    @Override
    public boolean addReturnRequest(ActiveRental activeRental, Member loggedInMember) {
        String sql = "INSERT INTO return_request (rental_id, member_id, book_id, book_title, request_date, status) VALUES (?, ?, ?, ?, ?, ?);";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);

            preparedStatement.setObject(1,activeRental.getRentalID());
            preparedStatement.setObject(2,loggedInMember.getMemberId());
            preparedStatement.setObject(3,activeRental.getBookID());
            preparedStatement.setObject(4,activeRental.getDueDate());
            preparedStatement.setObject(5, LocalDate.now());
            preparedStatement.setObject(6,RequestStatus.PENDING.name());

            return preparedStatement.executeUpdate()>0;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String getReturnRequestStatus(int rentalID) {
        String sql= "SELECT status FROM return_request WHERE rental_id = ?;";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);

            preparedStatement.setObject(1,rentalID);
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            return resultSet.getString("status");


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean searchReturnRequestIfExist(int rentalID) {
        String sql = "SELECT COUNT(*) FROM return_request WHERE rental_id = ?";

        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);

            preparedStatement.setObject(1,rentalID);
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            return resultSet.getInt(1) > 0;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResultSet getAllRequests() {
        String sql =
                "SELECT " +
                        "    res.reservation_id AS requestId, " +
                        "    res.member_id AS memberId, " +
                        "    res.book_id AS bookId, " +
                        "    b.available_quantity AS available_quantity, " +
                        "    res.reservation_date AS requestDate, " +
                        "    res.status AS status, " +
                        "    'Reservation' AS requestType " +
                        "FROM reservation_request res " +
                        "JOIN book b ON res.book_id = b.book_id " +
                        "WHERE res.status = 'PENDING' " +

                        "UNION ALL " +

                        "SELECT " +
                        "    ret.request_id AS requestId, " +
                        "    ret.member_id AS memberId, " +
                        "    ret.book_id AS bookId, " +
                        "    b.available_quantity AS available_quantity, " +
                        "    ret.request_date AS requestDate, " +
                        "    ret.status AS status, " +
                        "    'Return' AS requestType " +
                        "FROM return_request ret " +
                        "JOIN book b ON ret.book_id = b.book_id " +
                        "WHERE ret.status = 'PENDING' " +

                        "ORDER BY requestDate DESC;";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);
            return preparedStatement.executeQuery();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

}
