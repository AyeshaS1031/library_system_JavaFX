package edu.icet.Service;

import edu.icet.model.ActiveRental;

import java.util.List;

public interface RentalManagementService {
    int getActiveRentalCount(int memberId);

    int getTotalRentalCount(int memberId);

    List<ActiveRental> getActiveRentalsByMemberId(int memberId);
}
