package edu.icet.Service.Impl;

import edu.icet.Repository.Impl.RentalRepositoryImpl;
import edu.icet.Repository.RentalRepository;
import edu.icet.Service.RentalManagementService;
import edu.icet.model.ActiveRental;
import edu.icet.model.Rental;
import edu.icet.model.RentalTable;
import edu.icet.model.RentalStatus;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class RentalManagementServiceImpl implements RentalManagementService {
    RentalRepository rentalRepository = new RentalRepositoryImpl();

    ObservableList rentalList = FXCollections.observableArrayList();
    @Override
    public int getActiveRentalCount(int memberId) {
        return rentalRepository.countRentalsByStatus(memberId, RentalStatus.ACTIVE);
    }

    @Override
    public int getTotalRentalCount(int memberId) {
        return rentalRepository.countRentalsByID(memberId);
    }

    @Override
    public List<ActiveRental> getActiveRentalsByMemberId(int memberId) {
        return rentalRepository.activeRentalsById(memberId);
    }

    @Override
    public ObservableList<RentalTable> getAllMyRentalsById(int memberId) {
        return rentalRepository.getAllMyRentalsById(memberId);
    }

    @Override
    public int getTotalActiveRentalCount() {
        List<Rental> ActiveRentalList = rentalRepository.getAllActiveRentals();
        return ActiveRentalList.size();
    }

    @Override
    public int getOverDueCount(){
        LocalDate today = LocalDate.now();
        return rentalRepository.getOverDueRentalsCount(today);
    }

    @Override
    public int generateNextRentalId() {
        return rentalRepository.getLastRentalId();
    }

    @Override
    public boolean addRentalRecord(int memberID, int bookID, LocalDate dueDate, LocalDate issueDate, RentalStatus rentalStatus) {
        return rentalRepository.addRentalRecord(memberID,bookID,dueDate,issueDate,rentalStatus);
    }

    @Override
    public Boolean getBookRentalStatus(int bookId) {
        return rentalRepository.getBookRentalStatus(bookId);
    }

    @Override
    public boolean isBookRentedByMember(String bookId, String memberId) {
        return rentalRepository.isBookRentedByMember(bookId,memberId);
    }

    @Override
    public Rental getRentalById(String memberId, String bookId) {
        ResultSet resultSet = rentalRepository.getRentalById(memberId,bookId);
        try {
            resultSet.next();
            Date date = resultSet.getDate("return_date");
            LocalDate returnDate = (date != null) ? date.toLocalDate(): null;
            return new Rental(
                    resultSet.getInt("rental_id"),
                    resultSet.getInt("member_id"),
                    resultSet.getInt("book_id"),
                    resultSet.getDate("issue_date").toLocalDate(),
                    resultSet.getDate("due_date").toLocalDate(),
                    returnDate,
                    resultSet.getDouble("fine"),
                    RentalStatus.valueOf(resultSet.getString("status"))
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean updateRentalRecord(String memberId, String bookId, LocalDate today, String fine) {
        return rentalRepository.updateRentalrecord(memberId,bookId,today,fine);
    }

    @Override
    public ObservableList getAllRentals() {
        ResultSet resultSet = rentalRepository.getAllRentals();
        try {
            while (resultSet.next()) {
                Date date = resultSet.getDate("return_date");
                LocalDate returnDate = (date != null) ? date.toLocalDate() : null;
                rentalList.add(new Rental(
                        resultSet.getInt("rental_id"),
                        resultSet.getInt("member_id"),
                        resultSet.getInt("book_id"),
                        resultSet.getDate("issue_date").toLocalDate(),
                        resultSet.getDate("due_date").toLocalDate(),
                        returnDate,
                        resultSet.getDouble("fine"),
                        RentalStatus.valueOf(resultSet.getString("status")))
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return rentalList;
    }

    @Override
    public void updateDueDate(int rentalID) {
        rentalRepository.updateDueDate(rentalID);
    }
}
