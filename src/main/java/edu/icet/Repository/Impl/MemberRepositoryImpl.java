package edu.icet.Repository.Impl;

import edu.icet.Repository.MemberRepository;
import edu.icet.db.DBConnection;
import edu.icet.model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class MemberRepositoryImpl implements MemberRepository {

    @Override
    public Member searchByID(String memberID) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM member where member_id=?");
            preparedStatement.setObject(1, memberID);
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            return new Member(
                    resultSet.getInt("member_id"),
                    resultSet.getString("name"),
                    resultSet.getString("email"),
                    resultSet.getString("phone"),
                    resultSet.getString("address"),
                    resultSet.getString("password"),
                    resultSet.getDate("membership_date").toLocalDate(),
                    resultSet.getDate("membership_expiry").toLocalDate()
            );

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean renewMemberShip(int memberId) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE member SET membership_expire_date = DATE_ADD(membership_expire_date, INTERVAL 1 YEAR) WHERE member_id = ?");
            preparedStatement.setObject(1,memberId);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean updateMemberDetails(int memberId, String name, String email, String contact) {
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement("UPDATE member SET name = ? ,  email = ?,  phone= ? WHERE member_id= ?;");

            preparedStatement.setObject(1,name);
            preparedStatement.setObject(2,email);
            preparedStatement.setObject(3,contact);
            preparedStatement.setObject(4,memberId);

            return preparedStatement.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean updatePassword(String password, int memberId) {
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement("UPDATE member SET password = ? WHERE member_id= ?;");
            preparedStatement.setObject(1,password);
            preparedStatement.setObject(2,memberId);
            return preparedStatement.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean updateAddress(int memberId, String address) {
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement("UPDATE member SET address = ? WHERE member_id= ?;");
            preparedStatement.setObject(1,address);
            preparedStatement.setObject(2,memberId);
            return preparedStatement.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResultSet getAllMembers() {
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement("SELECT * FROM member;");
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResultSet getLastMemberId() {
        String sql = "SELECT member_id FROM member ORDER BY member_id DESC LIMIT 1";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Boolean addMember(String name, String email, String phone, String address, LocalDate membershipDate, LocalDate expiry) {
        String sql = "INSERT INTO member(name,email,phone,address,membership_date,membership_expiry) VALUES (?,?,?,?,?,?);";
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement(sql);
            preparedStatement.setObject(1,name);
            preparedStatement.setObject(2,email);
            preparedStatement.setObject(3,phone);
            preparedStatement.setObject(4,address);
            preparedStatement.setObject(5,membershipDate);
            preparedStatement.setObject(6,expiry);

            return preparedStatement.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
