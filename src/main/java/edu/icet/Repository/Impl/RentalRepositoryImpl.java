package edu.icet.Repository.Impl;

import edu.icet.Repository.RentalRepository;
import edu.icet.db.DBConnection;
import edu.icet.model.Rental;
import edu.icet.model.RentalStatus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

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
    public List<Rental> ActiveRentalsById(int memberId) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
