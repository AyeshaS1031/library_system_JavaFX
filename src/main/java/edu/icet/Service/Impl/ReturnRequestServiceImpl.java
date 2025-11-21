package edu.icet.Service.Impl;

import edu.icet.Repository.Impl.ReturnRequestRepositoryImpl;
import edu.icet.Repository.ReturnRequestRepository;
import edu.icet.Service.ReturnRequestService;
import edu.icet.model.ActiveRental;
import edu.icet.model.Member;

public class ReturnRequestServiceImpl implements ReturnRequestService {
    ReturnRequestRepository rentalRequestRepository = new ReturnRequestRepositoryImpl();
    @Override
    public boolean RequestReturn(ActiveRental activeRental, Member loggedInMember) {
        return rentalRequestRepository.AddReturnRequest(activeRental,loggedInMember) ;
    }

    @Override
    public String getRequestStatus(int rentalID) {
        return rentalRequestRepository.getRequestStatus(rentalID);
    }

    @Override
    public boolean searchRequestIfExist(int rentalID) {
        return rentalRequestRepository.searchRequestIfExist(rentalID);
    }




}
