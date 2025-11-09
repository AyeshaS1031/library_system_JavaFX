package edu.icet.Repository;

import edu.icet.model.RentalStatus;

public interface RentalRepository {
    int countRentalsByStatus(int memberId, RentalStatus rentalStatus);

    int countRentalsByID(int memberId);
}
