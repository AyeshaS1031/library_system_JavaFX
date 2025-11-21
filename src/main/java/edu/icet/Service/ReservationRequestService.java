package edu.icet.Service;

import edu.icet.model.Book;
import edu.icet.model.CartItem;

import java.util.List;

public interface ReservationRequestService {
    List<Book> getRequest(int memberId);

    boolean addRequestToRent(CartItem reserveBook, int memberId);

    String getRequestStatus(int bookId, int memberId);

    boolean searchRequestIfExist(CartItem reserveBook, int memberId);
}
