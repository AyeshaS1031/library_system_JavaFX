package edu.icet.Service.Impl;

import com.mysql.cj.protocol.Resultset;
import edu.icet.Repository.Impl.MemberRepositoryImpl;
import edu.icet.Repository.MemberRepository;
import edu.icet.Service.MemberManagementService;
import edu.icet.db.DBConnection;
import edu.icet.model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MemberManagementServiceImpl implements MemberManagementService {

    MemberRepository memberRepository = new MemberRepositoryImpl();

    @Override
    public Member searchMember(String MemberID) {
        return memberRepository.searchByID(MemberID);

    }

    @Override
    public boolean renewMemberShip(int memberId) {
        return memberRepository.renewMemberShip(memberId);
    }
}
