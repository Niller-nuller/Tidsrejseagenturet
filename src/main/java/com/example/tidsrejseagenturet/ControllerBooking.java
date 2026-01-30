package com.example.tidsrejseagenturet;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.HBox;

public class ControllerBooking {


    private Label bookingTitle;

    @FXML
    private Label chosenTidsmaskine;
    @FXML
    private Label chosenTidsalder;
    @FXML
    private Label chosenGuide;

    ///  MenuButton
    @FXML
    MenuButton menuTidsmaskine = new MenuButton("Vælg Tidsmaskine");
    @FXML
    MenuButton menuTidsalder = new MenuButton("Vælg Tidsalder");
    @FXML
    MenuButton menuGuide = new MenuButton("Vælg Guide");

    ///  MenuItem til Tidsmaskine
    MenuItem tidsmaskine_DeLorean = new MenuItem("DeLorean");
    MenuItem tidsmaskine_DaggerofTime = new MenuItem("Dagger of Time");
    MenuItem tidsmaskine_PhoneBooth = new MenuItem("Phone Booth");

    ///  MenuItem til Tidsalder
    MenuItem tidsalder_stenalder = new MenuItem("Stenalder");
    MenuItem tidsalder_middelalder = new MenuItem("Middelalder");
    MenuItem tidsalder_vikingetiden = new MenuItem("Vikingetiden");

    ///  MenuItem til Guides
    MenuItem guide_drBrown = new MenuItem("Dr. Brown");
    MenuItem guide_professorDoom = new MenuItem("Professor Doom");
    MenuItem guide_megaMind = new MenuItem("Mega Mind");

    public void initialize(){
        menuButtonService();
    }

    public void updateHUD() {

    }

    public void menuButtonService () {
        menuTidsmaskine.getItems().clear();
        menuTidsalder.getItems().clear();
        menuGuide.getItems().clear();

        tidsmaskine_DeLorean.setOnAction(event -> chosenTidsmaskine.setText("DeLorean"));
        tidsmaskine_DaggerofTime.setOnAction(event -> chosenTidsmaskine.setText("Dagger Of Time"));
        tidsmaskine_PhoneBooth.setOnAction(event -> chosenTidsmaskine.setText("Phone Booth"));

        tidsalder_stenalder.setOnAction(event -> chosenTidsalder.setText("Stenalder"));
        tidsalder_middelalder.setOnAction(event -> chosenTidsalder.setText("Middelalder"));
        tidsalder_vikingetiden.setOnAction(event -> chosenTidsalder.setText("Vikingetiden"));

        guide_drBrown.setOnAction(event -> chosenGuide.setText("Dr. Brown"));
        guide_megaMind.setOnAction(event -> chosenGuide.setText("Mega Mind"));
        guide_professorDoom.setOnAction(event -> chosenGuide.setText("Professor Doom"));

        menuTidsmaskine.getItems().addAll(tidsmaskine_DeLorean, tidsmaskine_DaggerofTime, tidsmaskine_PhoneBooth);
        menuTidsalder.getItems().addAll(tidsalder_stenalder, tidsalder_middelalder, tidsalder_vikingetiden);
        menuGuide.getItems().addAll(guide_drBrown, guide_megaMind, guide_professorDoom);

    }
}
