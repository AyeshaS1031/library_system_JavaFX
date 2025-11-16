package edu.icet.Stage;

import javafx.stage.Stage;

public class CreateStage {

    private static Stage adminStage;
    private static Stage memberDashboard;
    private static Stage browseBook;
    private static Stage memberCart;
    private static Stage myRentals;
    private static Stage myProfile;



    public static Stage createAdminStage(){
        return adminStage == null? adminStage=new Stage():adminStage;
    }

    public static Stage createMemberDashboard() {
        return memberDashboard == null? memberDashboard=new Stage():memberDashboard;
    }

    public static Stage createBrowseBook() {
        return browseBook == null? browseBook=new Stage():browseBook;
    }
    public static Stage createMemberCart() {
        return memberCart == null? memberCart=new Stage():memberCart;
    }

    public static Stage createMyRentals() {
        return myRentals == null? myRentals=new Stage():myRentals;
    }

    public static Stage createMyProfile() {
        return myProfile == null? myProfile=new Stage():myProfile;
    }
}
