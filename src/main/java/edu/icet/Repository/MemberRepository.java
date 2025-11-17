package edu.icet.Repository;

import edu.icet.model.Member;
import javafx.collections.ObservableList;

import java.sql.ResultSet;
import java.util.List;


public interface MemberRepository {
    Member searchByID(String memberID);

    boolean renewMemberShip(int memberId);

    boolean updateMemberDetails(int memberId, String name, String email, String contact);

    boolean updatePassword(String password, int memberId);

    boolean updateAddress(int memberId, String address);

    ResultSet getAllMembers();
}
