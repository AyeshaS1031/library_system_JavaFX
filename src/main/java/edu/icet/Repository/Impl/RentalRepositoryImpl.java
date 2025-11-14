package edu.icet.Repository.Impl;

import edu.icet.Repository.RentalRepository;
import edu.icet.db.DBConnection;
import edu.icet.model.ActiveRental;
import edu.icet.model.RentalTable;
import edu.icet.model.RentalStatus;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RentalRepositoryImpl implements RentalRepository {

    ObservableList<RentalTable> rentals = FXCollections.observableArrayList();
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
    public List<ActiveRental> ActiveRentalsById(int memberId) {
        List< ActiveRental > rentals = new ArrayList<>();
        String sql=("SELECT rental.rental_id, rental.book_id, rental.issue_date, rental.due_date, rental.status, book.title" +
                "        FROM rental" +
                "        JOIN book ON rental.book_id = book.book_id" +
                "        WHERE rental.member_id = ? AND rental.status = 'ACTIVE';");

        try {
            PreparedStatement preparedStatement =DBConnection.getInstance().getConnection().prepareStatement(sql);
            preparedStatement.setObject(1,memberId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                rentals.add(new ActiveRental(
                        resultSet.getInt("rental_id"),
                        resultSet.getInt("book_id"),
                        resultSet.getString("title"),
                        resultSet.getDate("issue_date").toLocalDate(),
                        resultSet.getDate("due_date").toLocalDate(),
                        RentalStatus.valueOf(resultSet.getString("status"))
                ));
            }
            return rentals;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public ObservableList<RentalTable> getAllRentals(int memberId) {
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
}
