package edu.icet.Repository;

import com.mysql.cj.protocol.Resultset;
import edu.icet.model.ActiveRental;
import edu.icet.model.Book;
import edu.icet.model.CartItem;
import edu.icet.model.Member;

import java.sql.ResultSet;
import java.util.List;

public interface RequestRepository {
    List<Book> getExistingResRequest(int memberId);

    boolean addReservationRequest(CartItem reserveBook, int memberId);

    String getResRequestStatus(int bookId, int memberId);

    boolean searchResRequestIfExist(CartItem reserveBook, int memberId);

    boolean addReturnRequest(ActiveRental activeRental, Member loggedInMember);

    String getReturnRequestStatus(int rentalID);

    boolean searchReturnRequestIfExist(int rentalID);

    ResultSet getAllRequests();
}
