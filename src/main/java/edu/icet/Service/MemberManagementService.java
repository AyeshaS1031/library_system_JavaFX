package edu.icet.Service;

import edu.icet.model.Member;

public interface MemberManagementService {
    Member searchMember(String MemberID);

    boolean renewMemberShip(int memberId);

    boolean updateMemberDetails(int memberId, String name, String email, String contact);

    boolean updatePassword(String password, int memberId);

    boolean updateAddressDetails(int memberId, String address);

    int getTotalMemberCount();
}
