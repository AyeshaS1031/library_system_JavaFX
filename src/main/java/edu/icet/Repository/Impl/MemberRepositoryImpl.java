package edu.icet.Repository.Impl;

import edu.icet.Repository.MemberRepository;
import edu.icet.db.DBConnection;
import edu.icet.model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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
}
