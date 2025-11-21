package edu.icet.Service.Impl;

import edu.icet.Repository.Impl.ReservationRepositoryImpl;
import edu.icet.Repository.ReservationRepository;
import edu.icet.Service.ReservationRequestService;
import edu.icet.model.Book;
import edu.icet.model.CartItem;

import java.util.List;

public class ReservationRequestServiceImpl implements ReservationRequestService {

    ReservationRepository reservationRepository = new ReservationRepositoryImpl();

    @Override
    public List<Book> getRequest(int memberId) {
        return reservationRepository.getRequest(memberId);
    }

    @Override
    public boolean addRequestToRent(CartItem reserveBook, int memberId) {
        return reservationRepository.AddReservationRequest(reserveBook,memberId);
    }

    @Override
    public String getRequestStatus(int bookId, int memberId) {
        return reservationRepository.getRequestStatus(bookId,memberId);
    }

    @Override
    public boolean searchRequestIfExist(CartItem reserveBook, int memberId) {
        return reservationRepository.searchRequestIfExist(reserveBook,memberId);
    }

}
