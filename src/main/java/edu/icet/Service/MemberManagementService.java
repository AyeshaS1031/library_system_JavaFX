package edu.icet.Service;

import edu.icet.model.Member;

public interface MemberManagementService {
    Member searchMember(String MemberID);

    boolean renewMemberShip(int memberId);
}
