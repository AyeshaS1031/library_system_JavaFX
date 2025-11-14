package edu.icet.Service;

import edu.icet.model.ActiveRental;
import edu.icet.model.Rental;
import javafx.collections.ObservableList;

import java.util.List;

public interface RentalManagementService {
    int getActiveRentalCount(int memberId);

    int getTotalRentalCount(int memberId);

    List<ActiveRental> getActiveRentalsByMemberId(int memberId);

    ObservableList<Rental> getAllRentals(int memberId);
}
