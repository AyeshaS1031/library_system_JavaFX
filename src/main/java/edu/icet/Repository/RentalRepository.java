package edu.icet.Repository;

import edu.icet.model.ActiveRental;
import edu.icet.model.RentalTable;
import edu.icet.model.RentalStatus;
import javafx.collections.ObservableList;

import java.util.List;

public interface RentalRepository {
    int countRentalsByStatus(int memberId, RentalStatus rentalStatus);

    int countRentalsByID(int memberId);

    List<ActiveRental> ActiveRentalsById(int memberId);

    ObservableList<RentalTable> getAllRentals(int memberId);
}
