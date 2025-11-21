package edu.icet.Repository.Impl;

import edu.icet.Repository.ReturnRequestRepository;
import edu.icet.db.DBConnection;
import edu.icet.model.ActiveRental;
import edu.icet.model.Member;
import edu.icet.model.RequestStatus;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class ReturnRequestRepositoryImpl implements ReturnRequestRepository {
    @Override
    public boolean AddReturnRequest(ActiveRental activeRental, Member loggedInMember) {
        String sql = "INSERT INTO request (rental_id, member_id, book_id, book_title, request_date, status) VALUES (?, ?, ?, ?, ?, ?);";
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
    public String getRequestStatus(int rentalID) {
        String sql= "SELECT status FROM request WHERE rental_id = ?;";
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
    public boolean searchRequestIfExist(int rentalID) {
        String sql = "SELECT COUNT(*) FROM request WHERE rental_id = ?";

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


}
