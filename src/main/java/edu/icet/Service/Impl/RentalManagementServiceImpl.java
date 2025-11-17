package edu.icet.Service.Impl;

import edu.icet.Repository.Impl.RentalRepositoryImpl;
import edu.icet.Repository.RentalRepository;
import edu.icet.Service.RentalManagementService;
import edu.icet.model.ActiveRental;
import edu.icet.model.Rental;
import edu.icet.model.RentalTable;
import edu.icet.model.RentalStatus;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.List;

public class RentalManagementServiceImpl implements RentalManagementService {
    RentalRepository rentalRepository = new RentalRepositoryImpl();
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
    public ObservableList<RentalTable> getAllRentals(int memberId) {
        return rentalRepository.getAllRentals(memberId);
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
}
