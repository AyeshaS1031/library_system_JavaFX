package edu.icet.Service;

import edu.icet.model.Member;
import javafx.collections.ObservableList;

import java.sql.SQLException;

public interface MemberManagementService {
    Member searchMember(String MemberID);

    boolean renewMemberShip(int memberId);

    boolean updateMemberDetails(int memberId, String name, String email, String contact);

    boolean updatePassword(String password, int memberId);

    boolean updateAddressDetails(int memberId, String address);

    int getTotalMemberCount() ;

    ObservableList<Member> getAllMembers() ;
}
