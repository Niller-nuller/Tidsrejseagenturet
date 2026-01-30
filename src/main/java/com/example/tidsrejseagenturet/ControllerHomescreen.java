package com.example.tidsrejseagenturet;

import javafx.event.ActionEvent;

import java.io.IOException;

public class ControllerHomescreen {


    public void onClickAdminPanel (ActionEvent event) throws IOException {
        SceneNavigator.switchTo(event, "AdminPanel");
    }

    public void onClickTidsmaskiner (ActionEvent event) {

    }

    public void onClickTidsalder (ActionEvent event) {

    }

    public void onClickAddUser (ActionEvent event) {

    }
}
