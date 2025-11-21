package edu.icet.Repository.Impl;

import edu.icet.Repository.RentalRepository;
import edu.icet.db.DBConnection;
import edu.icet.model.ActiveRental;
import edu.icet.model.Rental;
import edu.icet.model.RentalTable;
import edu.icet.model.RentalStatus;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.time.LocalDate;

public class RentalRepositoryImpl implements RentalRepository {


    @Override
    public int countRentalsByStatus(int memberId, RentalStatus rentalStatus) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT COUNT(*) FROM rental WHERE member_id = ? AND status = ?");
            preparedStatement.setObject(1,memberId);
            preparedStatement.setObject(2,rentalStatus.name());
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            return resultSet.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int countRentalsByID(int memberId) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT COUNT(*) FROM rental WHERE member_id = ? ");
            preparedStatement.setObject(1,memberId);
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            return resultSet.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ObservableList<ActiveRental> activeRentalsById(int memberId) {
        ObservableList< ActiveRental > activeRentals = FXCollections.observableArrayList();
        String sql=("SELECT rental.rental_id, rental.book_id, rental.issue_date, rental.due_date, rental.status, book.title" +
                "        FROM rental" +
                "        JOIN book ON rental.book_id = book.book_id" +
                "        WHERE rental.member_id = ? AND rental.status IN ('ACTIVE', 'OVERDUE');");

        try {
            PreparedStatement preparedStatement =DBConnection.getInstance().getConnection().prepareStatement(sql);
            preparedStatement.setObject(1,memberId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                activeRentals.add(new ActiveRental(
                        resultSet.getInt("rental_id"),
                        resultSet.getInt("book_id"),
                        resultSet.getString("title"),
                        resultSet.getDate("issue_date").toLocalDate(),
                        resultSet.getDate("due_date").toLocalDate(),
                        RentalStatus.valueOf(resultSet.getString("status"))
                ));
            }
            return activeRentals;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public ObservableList<RentalTable> getAllMyRentalsById(int memberId) {
        ObservableList<RentalTable> rentals = FXCollections.observableArrayList();

        String sql=("SELECT rental.rental_id, rental.member_id ,rental.book_id, rental.issue_date, rental.due_date, rental.return_date, rental.status, book.title" +
                "        FROM rental" +
                "        JOIN book ON rental.book_id = book.book_id" +
                "        WHERE rental.member_id = ? ");

        try {
            PreparedStatement preparedStatement =DBConnection.getInstance().getConnection().prepareStatement(sql);
            preparedStatement.setObject(1,memberId);
            ResultSet resultSet = preparedStatement.executeQuery();

            while(resultSet.next()){
                Date date = resultSet.getDate("return_date");
                LocalDate returnDate = (date != null) ? date.toLocalDate(): null;
                rentals.add(new RentalTable(
                        resultSet.getInt("rental_id"),
                        resultSet.getInt("member_id"),
                        resultSet.getInt("book_id"),
                        resultSet.getString("title"),
                        resultSet.getDate("issue_date").toLocalDate(),
                        resultSet.getDate("due_date").toLocalDate(),
                        returnDate,
                        RentalStatus.valueOf(resultSet.getString("status"))
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return rentals;
    }

    @Override
    public ObservableList<Rental> getAllActiveRentals() {
        ObservableList<Rental> allActiveRentals = FXCollections.observableArrayList();
        try {
            PreparedStatement preparedStatement =DBConnection.getInstance().getConnection().prepareStatement("SELECT * FROM rental WHERE status = 'ACTIVE';");
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                Date date = resultSet.getDate("return_date");
                LocalDate returnDate = (date != null) ? date.toLocalDate(): null;

                allActiveRentals.add(new Rental(
                        resultSet.getInt("rental_id"),
                        resultSet.getInt("member_id"),
                        resultSet.getInt("book_id"),
                        resultSet.getDate("issue_date").toLocalDate(),
                        resultSet.getDate("due_date").toLocalDate(),
                        returnDate,
                        resultSet.getDouble("fine"),
                        RentalStatus.valueOf(resultSet.getString("status"))
                ));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return allActiveRentals;
    }

    @Override
    public int getOverDueRentalsCount(LocalDate today) {
        String sql = "SELECT COUNT(*) FROM rental WHERE due_date < ? AND return_date IS NULL AND status = 'OVERDUE' ;";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);
            preparedStatement.setObject(1,today);
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            return resultSet.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public int getLastRentalId() {
        String sql = "SELECT rental_id FROM rental ORDER BY rental_id DESC LIMIT 1";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            return resultSet.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean addRentalRecord(int memberID, int bookID, LocalDate dueDate, LocalDate issueDate, RentalStatus rentalStatus) {
        String sql = "INSERT INTO rental( member_id,book_id,issue_date,due_date,status) VALUES (?, ?, ?, ?, ?);";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);

            preparedStatement.setObject(1,memberID);
            preparedStatement.setObject(2,bookID);
            preparedStatement.setObject(3,issueDate);
            preparedStatement.setObject(4,dueDate);
            preparedStatement.setObject(5,rentalStatus.name());

            return preparedStatement.executeUpdate()>0;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Boolean getBookRentalStatus(int bookId) {
        String sql = "SELECT COUNT(*) FROM rental WHERE book_id = ? AND return_date IS NULL;";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);

            preparedStatement.setObject(1,bookId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next() && resultSet.getInt(1) > 0) {
                return true;
            }
            return false;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean isBookRentedByMember(String bookId, String memberId) {
        String sql = "SELECT COUNT(*) FROM rental WHERE book_id = ? AND member_id = ? AND return_date IS NULL;";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);
            preparedStatement.setObject(1,bookId);
            preparedStatement.setObject(2,memberId);

            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next() && resultSet.getInt(1)>0) {
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    @Override
    public ResultSet getRentalById(String memberId, String bookId) {
        String sql = "SELECT * FROM rental where member_id = ? AND book_id = ?";
        try{
            PreparedStatement preparedStatement =DBConnection.getInstance().getConnection().prepareStatement(sql);
            preparedStatement.setObject(1,memberId);
            preparedStatement.setObject(2,bookId);
            return preparedStatement.executeQuery();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean updateRentalrecord(String memberId, String bookId, LocalDate today, String fine) {
        String sql = "UPDATE rental SET return_date = ?, fine = ?, status = 'RETURNED' WHERE member_id = ? AND book_id= ? ;";
        try{
            PreparedStatement preparedStatement =DBConnection.getInstance().getConnection().prepareStatement(sql);
            preparedStatement.setObject(1,today);
            preparedStatement.setObject(2,fine);
            preparedStatement.setObject(3,memberId);
            preparedStatement.setObject(4,bookId);

            return preparedStatement.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResultSet getAllRentals() {
        String sql = "SELECT * FROM rental ;";
        try{
            PreparedStatement preparedStatement =DBConnection.getInstance().getConnection().prepareStatement(sql);
            return preparedStatement.executeQuery();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void updateDueDate(int rentalID) {
        String sql = "UPDATE rental SET status = 'OVERDUE' WHERE rental_id = ? ;";
        try{
            PreparedStatement preparedStatement =DBConnection.getInstance().getConnection().prepareStatement(sql);
            preparedStatement.setObject(1,rentalID);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
