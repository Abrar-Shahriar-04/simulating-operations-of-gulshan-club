package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.AppendableObjectOutputStream;
import com.example.imtiaz_2520903.model.RequestFacilityBooking;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

import java.time.LocalDate;

public class RequestFacilityBookingViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxFacility;
    @javafx.fxml.FXML
    private DatePicker DatePickerBookingDate;
    @javafx.fxml.FXML
    private TextField TFStartTime;
    @javafx.fxml.FXML
    private TextField TFEndTime;
    @javafx.fxml.FXML
    private TextField TFParticipantCount;
    @javafx.fxml.FXML
    private TextArea TAPurposeOfBooking;
    @javafx.fxml.FXML
    private Label LabelAvailabilityResult;
    @javafx.fxml.FXML
    private TableView<RequestFacilityBooking> TableViewData;
    @javafx.fxml.FXML
    private TableColumn<RequestFacilityBooking, String> ColBookingFacility;
    @javafx.fxml.FXML
    private TableColumn<RequestFacilityBooking, LocalDate> ColBookingDate;
    @javafx.fxml.FXML
    private TableColumn<RequestFacilityBooking, String> ColBookingStatus;
    @javafx.fxml.FXML
    private Label LabelShowMassage;

    @javafx.fxml.FXML
    public void initialize() {
        ComboBoxFacility.getItems().addAll("Gym", "Swimming Pool", "Tennis Court", "Restaurant", "Sports Lounge");
        ColBookingFacility.setCellValueFactory(new PropertyValueFactory<>("Facility"));
        ColBookingDate.setCellValueFactory(new PropertyValueFactory<>("BookingDate"));
        ColBookingStatus.setCellValueFactory(new PropertyValueFactory<>("BookingStatus"));
    }

    @javafx.fxml.FXML
    public void handleCheckFacilityAvailability(ActionEvent actionEvent) {
        if (ComboBoxFacility.getValue() == null || DatePickerBookingDate.getValue() == null || TFStartTime.getText().isEmpty() || TFEndTime.getText().isEmpty()) {
            AlertUntil.errorAlert("Please select facility, date and time!");
            return;
        }
        if (DatePickerBookingDate.getValue().isBefore(LocalDate.now())) {


            AlertUntil.errorAlert("Please select a valid booking date!");

            return;
        }
        LabelAvailabilityResult.setText("Facility is available for request. Final confirmation is pending.");
    }

    @javafx.fxml.FXML
    public void handleSubmitFacilityBooking(ActionEvent actionEvent) {
        String facility = ComboBoxFacility.getValue();
        LocalDate date = DatePickerBookingDate.getValue();
        String start = TFStartTime.getText();
        String end = TFEndTime.getText();
        String countText = TFParticipantCount.getText();
        String purpose = TAPurposeOfBooking.getText();


        if (facility == null || date == null || start.isEmpty() || end.isEmpty() || countText.isEmpty() || purpose.isEmpty()) {
            AlertUntil.errorAlert("Please fill up all fields!");
            return;
        }
        int count;
        try {
            count = Integer.parseInt(countText);
        }
        catch (NumberFormatException e) {
            AlertUntil.errorAlert("Enter valid participant count!");
            return;
        }
        if (count <= 0) {
            AlertUntil.errorAlert("Participant count must be greater than zero!");
            return;
        }
        RequestFacilityBooking booking = new RequestFacilityBooking("M001", facility, date, start, end, count, purpose, "Pending");

        File f = new File("Facility Booking.bin");

        try {
            FileOutputStream fos;
            ObjectOutputStream oos;

            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {

                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(booking);
            oos.close();
            TableViewData.getItems().add(booking);
            LabelShowMassage.setText("Booking request submitted!");
        }
        catch (Exception e) {

            AlertUntil.errorAlert("File is not save!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleClearAllInputField(ActionEvent actionEvent) {
        ComboBoxFacility.setValue(null); DatePickerBookingDate.setValue(null); TFStartTime.clear(); TFEndTime.clear(); TFParticipantCount.clear(); TAPurposeOfBooking.clear(); LabelAvailabilityResult.setText(""); TableViewData.getSelectionModel().clearSelection(); LabelShowMassage.setText("All fields cleared!");
    }

    @javafx.fxml.FXML
    public void handleBackToClubMemberDashBoard(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "ClubMemberDashboardView.fxml", "Club Member Dashboard");

    }

}
