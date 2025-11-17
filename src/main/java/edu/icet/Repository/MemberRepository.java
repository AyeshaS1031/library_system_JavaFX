package edu.icet.Repository;

import edu.icet.model.Member;

import java.sql.ResultSet;
import java.time.LocalDate;


public interface MemberRepository {
    Member searchByID(String memberID);

    boolean renewMemberShip(int memberId);

    boolean updateMemberDetails(int memberId, String name, String email, String contact);

    boolean updatePassword(String password, int memberId);

    boolean updateAddress(int memberId, String address);

    ResultSet getAllMembers();

    ResultSet getLastMemberId();

    Boolean addMember(String name, String email, String phone, String address, LocalDate membershipDate,LocalDate expiry);
}
