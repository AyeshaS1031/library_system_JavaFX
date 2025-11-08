package edu.icet.Stage;

import javafx.stage.Stage;

public class CreateStage {
    private static Stage adminDashboard;
    private static Stage memberDashboard;


    public static Stage createAdminDashboard(){
        return adminDashboard == null? adminDashboard=new Stage():adminDashboard;
    }

    public static Stage createMemberDashboard() {
        return memberDashboard == null? memberDashboard=new Stage():memberDashboard;
    }


}
