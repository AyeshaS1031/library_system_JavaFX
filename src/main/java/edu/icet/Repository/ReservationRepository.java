package edu.icet.Repository;

import edu.icet.model.Book;
import edu.icet.model.CartItem;

import java.util.List;

public interface ReservationRepository {
    List<Book> getRequest(int memberId);

    boolean AddReservationRequest(CartItem reserveBook, int memberId);

    String getRequestStatus(int bookId, int memberId);

    boolean searchRequestIfExist(CartItem reserveBook, int memberId);
}
