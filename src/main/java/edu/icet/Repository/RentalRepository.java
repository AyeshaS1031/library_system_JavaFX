package edu.icet.Repository;

import edu.icet.model.ActiveRental;
import edu.icet.model.Rental;
import edu.icet.model.RentalTable;
import edu.icet.model.RentalStatus;
import javafx.collections.ObservableList;

import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.List;

public interface RentalRepository {
    int countRentalsByStatus(int memberId, RentalStatus rentalStatus);

    int countRentalsByID(int memberId);

    List<ActiveRental> activeRentalsById(int memberId);

    ObservableList<RentalTable> getAllMyRentalsById(int memberId);

    ObservableList<Rental> getAllActiveRentals();

    int getOverDueRentalsCount(LocalDate today);

    int getLastRentalId();

    boolean addRentalRecord(int memberID, int bookID, LocalDate dueDate, LocalDate issueDate, RentalStatus rentalStatus);

    Boolean getBookRentalStatus(int bookId);

    boolean isBookRentedByMember(String bookId, String memberId);

    ResultSet getRentalById(String memberId, String bookId);

    boolean updateRentalrecord(String memberId, String bookId, LocalDate today, String fine);

    ResultSet getAllRentals();

    void updateDueDate(int rentalID);
}
