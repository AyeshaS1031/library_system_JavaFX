package edu.icet.Repository;

import edu.icet.model.Member;


public interface MemberRepository {
    Member searchByID(String memberID);
}
