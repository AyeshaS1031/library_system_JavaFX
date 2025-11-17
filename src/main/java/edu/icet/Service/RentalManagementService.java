package edu.icet.Service;

import edu.icet.model.ActiveRental;
import edu.icet.model.RentalStatus;
import edu.icet.model.RentalTable;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.List;

public interface RentalManagementService {
    int getActiveRentalCount(int memberId);

    int getTotalRentalCount(int memberId);

    List<ActiveRental> getActiveRentalsByMemberId(int memberId);

    ObservableList<RentalTable> getAllRentals(int memberId);

    int getTotalActiveRentalCount();

    int getOverDueCount() ;

    int generateNextRentalId();

    boolean addRentalRecord(int memberID, int bookID, LocalDate value, LocalDate issueDate, RentalStatus rentalStatus);

    Boolean getBookRentalStatus(int bookId);
}
