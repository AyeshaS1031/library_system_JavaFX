package edu.icet.Service.Impl;

import edu.icet.Repository.Impl.MemberRepositoryImpl;
import edu.icet.Repository.MemberRepository;
import edu.icet.Service.MemberManagementService;
import edu.icet.model.Member;
import javafx.collections.ObservableList;

import java.util.List;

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

    @Override
    public boolean updateMemberDetails(int memberId, String name, String email, String contact) {
        return memberRepository.updateMemberDetails(memberId,name,email,contact);
    }

    @Override
    public boolean updatePassword(String password, int memberId) {
        return memberRepository.updatePassword(password,memberId);
    }

    @Override
    public boolean updateAddressDetails(int memberId, String address) {
        return memberRepository.updateAddress(memberId,address);
    }

    @Override
    public int getTotalMemberCount() {
        ObservableList<Member> memberList = memberRepository.getAllMembers();
        return memberList.size();
    }
}
