package com.example.tidsrejseagenturet;

import database.BookingRepository;
import database.GuideRepository;
import database.TimePeriodRepository;
import database.TimemachineRepository;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import model.*;

import java.io.IOException;
import java.sql.SQLException;

public class ControllerBooking {

    private Customer customer;
    private int tidsmaskineID;
    private int tidsalderID;
    private int guideID;

    private boolean initialized = false;

    private final ObservableList<Guide> guideObservableList = FXCollections.observableArrayList();
    private final ObservableList<Timemachine> timemachineObservableList = FXCollections.observableArrayList();
    private final ObservableList<TimePeriod> timePeriodObservableList = FXCollections.observableArrayList();
    private final ObservableList<Booking> bookingObservableList = FXCollections.observableArrayList();
    private final GuideRepository guideRepo = new GuideRepository();
    private final TimemachineRepository tmRepo = new TimemachineRepository();
    private final TimePeriodRepository timeRepo = new TimePeriodRepository();
    private final BookingRepository bookingRepo = new BookingRepository();

    @FXML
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

    @FXML
    private void initialize() {
        initialized = true;
        menuButtonService();
        refresh();
    }

    public void setCustomer(Customer bookingCustomer) {
        this.customer = bookingCustomer;
        refresh();
    }

    private void refresh() {
        if (!initialized || customer == null) return;

        bookingTitle.setText("Booking for " + customer.getName());

        System.out.println(customer.getId());
        System.out.println(customer.getName());
        System.out.println(customer.getEmail());
    }

    public Customer getCustomer() {
        return customer;
    }

    public void onClickExit (ActionEvent event) throws IOException {
        SceneNavigator.switchTo(event, "Homescreen.fxml");
    }


    public void menuButtonService () {
        menuTidsmaskine.getItems().clear();
        menuTidsalder.getItems().clear();
        menuGuide.getItems().clear();

        try {
            guideObservableList.addAll(guideRepo.initializeGuide());
            timemachineObservableList.addAll(tmRepo.initializeTimeMachine());
            timePeriodObservableList.addAll(timeRepo.initializeTimeperiod());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        for (Guide guide : guideObservableList){
            MenuItem menuItem = new MenuItem(guide.getName());
            menuItem.setOnAction(event -> {
                chosenGuide.setText(guide.getName());
                guideID = guide.getId();
            });
            menuGuide.getItems().add(menuItem);
        }
        for (Timemachine timemachine : timemachineObservableList){
            if (timemachine.getStatus().equals("Available")){
            MenuItem menuItem = new MenuItem(timemachine.getName());
            menuItem.setOnAction(event -> {
                chosenTidsmaskine.setText(timemachine.getName());
                tidsmaskineID = timemachine.getId();
            });
            menuTidsmaskine.getItems().add(menuItem);}
        }
        for (TimePeriod timeperiod : timePeriodObservableList){
            MenuItem menuItem = new MenuItem(timeperiod.getName());
            menuItem.setOnAction(event -> {
                chosenTidsalder.setText(timeperiod.getName());
                tidsalderID = timeperiod.getId();
            });
            menuTidsalder.getItems().addAll(menuItem);
        }


    }

    @FXML
    public void onClickBooking () {
        for (int i = 0; i <= bookingObservableList.size(); i++){
            if (bookingObservableList.isEmpty()){
                try {
                    bookingRepo.saveBooking(customer.getId(),tidsmaskineID,tidsalderID,guideID);
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setHeaderText("New Booking");
                    alert.setContentText("Booking created for: " + customer.getName());
                    alert.showAndWait();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            else {
                if (i != bookingObservableList.get(i).getId()) {
                    try {
                        bookingRepo.saveBooking(customer.getId(),tidsmaskineID,tidsalderID,guideID);
                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setHeaderText("New Booking");
                        alert.setContentText("Booking created for: " + customer.getName());
                        alert.showAndWait();
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    System.out.println("Error ClickBooking");
                }
            }
        }
    }

}
