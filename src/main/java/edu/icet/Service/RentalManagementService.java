package edu.icet.Service;

import edu.icet.model.ActiveRental;
import edu.icet.model.Rental;
import edu.icet.model.RentalStatus;
import edu.icet.model.RentalTable;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.List;

public interface RentalManagementService {
    int getActiveRentalCount(int memberId);

    int getTotalRentalCount(int memberId);

    List<ActiveRental> getActiveRentalsByMemberId(int memberId);

    ObservableList<RentalTable> getAllMyRentalsById(int memberId);

    int getTotalActiveRentalCount();

    int getOverDueCount() ;

    int generateNextRentalId();

    boolean addRentalRecord(int memberID, int bookID, LocalDate value, LocalDate issueDate, RentalStatus rentalStatus);

    Boolean getBookRentalStatus(int bookId);

    boolean isBookRentedByMember(String bookId, String memberId);

    Rental getRentalById(String memberId, String bookId);

    boolean updateRentalRecord(String memberId, String bookId, LocalDate now, String fine);

    ObservableList getAllRentals();

    void updateDueDate(int rentalID);
}
