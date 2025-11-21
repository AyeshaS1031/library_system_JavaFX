package edu.icet.Service;

import edu.icet.model.ActiveRental;
import edu.icet.model.CartItem;
import edu.icet.model.Member;

import java.util.List;

public interface ReturnRequestService {
    boolean RequestReturn(ActiveRental activeRental, Member loggedInMember);

    String getRequestStatus(int rentalID);

    boolean searchRequestIfExist(int rentalID);



}
