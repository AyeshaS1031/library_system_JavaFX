package edu.icet.Service;

import edu.icet.model.*;
import javafx.collections.ObservableList;

import java.util.List;

public interface RequestManagementService {
    List<Book> getExistingResRequest(int memberId);

    boolean addReservationRequest(CartItem reserveBook, int memberId);

    String getResRequestStatus(int bookId, int memberId);

    boolean searchResRequestIfExist(CartItem reserveBook, int memberId);

    boolean requestReturn(ActiveRental activeRental, Member loggedInMember);

    String getReturnRequestStatus(int rentalID);

    boolean searchReturnRequestIfExist(int rentalID);

    List<Requests> getAllRequests();
}
