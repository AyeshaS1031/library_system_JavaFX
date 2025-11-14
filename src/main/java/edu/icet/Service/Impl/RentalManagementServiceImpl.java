package edu.icet.Service.Impl;

import edu.icet.Repository.Impl.RentalRepositoryImpl;
import edu.icet.Repository.RentalRepository;
import edu.icet.Service.RentalManagementService;
import edu.icet.model.ActiveRental;
import edu.icet.model.RentalTable;
import edu.icet.model.RentalStatus;
import javafx.collections.ObservableList;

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
        return rentalRepository.ActiveRentalsById(memberId);
    }

    @Override
    public ObservableList<RentalTable> getAllRentals(int memberId) {
        return rentalRepository.getAllRentals(memberId);
    }
}
