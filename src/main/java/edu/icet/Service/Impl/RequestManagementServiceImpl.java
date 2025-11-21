package edu.icet.Service.Impl;

import edu.icet.Repository.Impl.RequestRepositoryImpl;
import edu.icet.Repository.RequestRepository;
import edu.icet.Service.RequestManagementService;
import edu.icet.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class RequestManagementServiceImpl implements RequestManagementService {
    RequestRepository requestRepository = new RequestRepositoryImpl();

    @Override
    public List<Book> getExistingResRequest(int memberId) {
        return requestRepository.getExistingResRequest(memberId);
    }

    @Override
    public boolean addReservationRequest(CartItem reservedBook, int memberId) {
        return requestRepository.addReservationRequest(reservedBook,memberId);
    }

    @Override
    public String getResRequestStatus(int bookId, int memberId) {
        return requestRepository.getResRequestStatus(bookId,memberId);
    }

    @Override
    public boolean searchResRequestIfExist(CartItem reserveBook, int memberId) {
        return requestRepository.searchResRequestIfExist(reserveBook,memberId);
    }
    @Override
    public boolean requestReturn(ActiveRental activeRental, Member loggedInMember) {
        return requestRepository.addReturnRequest(activeRental,loggedInMember) ;
    }

    @Override
    public String getReturnRequestStatus(int rentalID) {
        return requestRepository.getReturnRequestStatus(rentalID);
    }

    @Override
    public boolean searchReturnRequestIfExist(int rentalID) {
        return requestRepository.searchReturnRequestIfExist(rentalID);
    }

    @Override
    public List<Requests> getAllRequests() {
        List<Requests> allRequests = FXCollections.observableArrayList();
        ResultSet resultSet = requestRepository.getAllRequests();
        try {
            while(resultSet.next()){
                allRequests.add(new Requests(
                        resultSet.getInt("requestId"),
                        resultSet.getInt("memberId"),
                        resultSet.getInt("bookId"),
                        resultSet.getInt("available_quantity"),
                        resultSet.getDate("requestDate").toLocalDate(),
                        RequestStatus.valueOf(resultSet.getString("status")),
                        resultSet.getString("requestType")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return allRequests;
    }


}
