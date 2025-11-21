package edu.icet.Repository;

import edu.icet.model.ActiveRental;
import edu.icet.model.Member;

public interface ReturnRequestRepository {
    boolean AddReturnRequest(ActiveRental activeRental, Member loggedInMember);

    String getRequestStatus(int rentalID);

    boolean searchRequestIfExist(int rentalID);


}
