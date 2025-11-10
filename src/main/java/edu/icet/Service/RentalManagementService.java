package edu.icet.Service;

import edu.icet.model.Rental;

import java.util.List;

public interface RentalManagementService {
    int getActiveRentalCount(int memberId);

    int getTotalRentalCount(int memberId);

    List<Rental> getActiveRentalsByMemberId(int memberId);
}
