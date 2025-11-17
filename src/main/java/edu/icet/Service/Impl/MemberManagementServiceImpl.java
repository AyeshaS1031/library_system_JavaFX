package edu.icet.Service.Impl;

import edu.icet.Repository.Impl.MemberRepositoryImpl;
import edu.icet.Repository.MemberRepository;
import edu.icet.Service.MemberManagementService;
import edu.icet.model.Member;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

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
    public int getTotalMemberCount()  {
        ObservableList<Member> memberList= FXCollections.observableArrayList();
        ResultSet resultSet = memberRepository.getAllMembers();
        try{
            while(resultSet.next()){
                memberList.add( new Member(resultSet.getInt("member_id"),
                        resultSet.getString("name"),
                        resultSet.getString("email"),
                        resultSet.getString("phone"),
                        resultSet.getString("address"),
                        resultSet.getString("password"),
                        resultSet.getDate("membership_date").toLocalDate(),
                        resultSet.getDate("membership_expiry").toLocalDate()));
            }
            return memberList.size();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ObservableList<Member> getAllMembers() {
        ObservableList<Member> memberList= FXCollections.observableArrayList();
        ResultSet resultSet = memberRepository.getAllMembers();
        try{
            while(resultSet.next()){
                memberList.add( new Member(
                        resultSet.getInt("member_id"),
                        resultSet.getString("name"),
                        resultSet.getString("email"),
                        resultSet.getString("phone"),
                        resultSet.getString("address"),
                        resultSet.getString("password"),
                        resultSet.getDate("membership_date").toLocalDate(),
                        resultSet.getDate("membership_expiry").toLocalDate()));
            }
            return memberList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getLastMemberID() {
        ResultSet resultSet = memberRepository.getLastMemberId();
        try {
            resultSet.next();
            return resultSet.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Boolean addMember(String name, String email, String phone, String address, LocalDate membershipDate, LocalDate expiry) {
        return memberRepository.addMember(name,email,phone,address,membershipDate,expiry);
    }
}
