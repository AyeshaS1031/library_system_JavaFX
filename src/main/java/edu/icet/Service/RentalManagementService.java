package edu.icet.Service;

import edu.icet.model.ActiveRental;
import edu.icet.model.RentalTable;
import javafx.collections.ObservableList;

import java.sql.SQLException;
import java.util.List;

public interface RentalManagementService {
    int getActiveRentalCount(int memberId);

    int getTotalRentalCount(int memberId);

    List<ActiveRental> getActiveRentalsByMemberId(int memberId);

    ObservableList<RentalTable> getAllRentals(int memberId);

    int getTotalActiveRentalCount();

    int getOverDueCount() ;
}
