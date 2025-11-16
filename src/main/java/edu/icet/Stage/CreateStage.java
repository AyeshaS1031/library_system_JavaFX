package edu.icet.Stage;

import javafx.stage.Stage;

public class CreateStage {

    private static Stage adminStage;
    private static Stage memberStage;
    private static Stage popUp;

    public static Stage createAdminStage(){
        return adminStage == null? adminStage=new Stage():adminStage;
    }

    public static Stage createMemberStage() {
        return memberStage == null? memberStage=new Stage():memberStage;
    }


    public static Stage createPopUp() {
        return popUp == null? popUp=new Stage():popUp;
    }
}
