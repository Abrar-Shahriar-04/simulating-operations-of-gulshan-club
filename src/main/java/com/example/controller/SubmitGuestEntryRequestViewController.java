package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.AppendableObjectOutputStream;
import com.example.imtiaz_2520903.model.SubmitGuestEntryRequest;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

import java.time.LocalDate;

public class SubmitGuestEntryRequestViewController
{
    @javafx.fxml.FXML
    private TextField TFGuestName;
    @javafx.fxml.FXML
    private TextField TFGuestPhone;
    @javafx.fxml.FXML
    private TextField TFGuestID;
    @javafx.fxml.FXML
    private DatePicker DatePickerVisitDate;
    @javafx.fxml.FXML
    private TextField TFArrivalTime;
    @javafx.fxml.FXML
    private TextArea TAPurposeOfVisit;
    @javafx.fxml.FXML
    private TableView<SubmitGuestEntryRequest> TableViewData;
    @javafx.fxml.FXML
    private TableColumn<SubmitGuestEntryRequest, String> ColGuestName;
    @javafx.fxml.FXML
    private TableColumn<SubmitGuestEntryRequest, LocalDate> ColVisitDate;
    @javafx.fxml.FXML
    private TableColumn<SubmitGuestEntryRequest, String> ColRequestStatus;
    @javafx.fxml.FXML
    private Label LabelShowMassage;

    @javafx.fxml.FXML
    public void initialize() {
        ColGuestName.setCellValueFactory(new PropertyValueFactory<>("GuestName"));
        ColVisitDate.setCellValueFactory(new PropertyValueFactory<>("VisitDate"));
        ColRequestStatus.setCellValueFactory(new PropertyValueFactory<>("RequestStatus"));
    }

    @javafx.fxml.FXML
    public void handleSubmitGuestEntryRequest(ActionEvent actionEvent) {

        String name = TFGuestName.getText();
        String phone = TFGuestPhone.getText();
        String guestID = TFGuestID.getText();
        LocalDate date = DatePickerVisitDate.getValue();
        String time = TFArrivalTime.getText();
        String purpose = TAPurposeOfVisit.getText();

        if (name.isEmpty() || phone.isEmpty() || guestID.isEmpty() || date == null || time.isEmpty() || purpose.isEmpty()) {

            AlertUntil.errorAlert("Please fill up all fields!");
            return; }
        SubmitGuestEntryRequest request = new SubmitGuestEntryRequest(name, phone, guestID, date, time, purpose, "Pending");


        File f = new File("Guest Entry Request.bin");

        try {
            FileOutputStream fos;
            ObjectOutputStream oos;
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(request);
            oos.close();
            TableViewData.getItems().add(request);
            LabelShowMassage.setText("Guest request submitted!");
        }
        catch (Exception e) {

            AlertUntil.errorAlert("File is not save!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleClearAllInputField(ActionEvent actionEvent) {
        TFGuestName.clear();
        TFGuestPhone.clear();
        TFGuestID.clear();
        DatePickerVisitDate.setValue(null);
        TFArrivalTime.clear();
        TAPurposeOfVisit.clear();
        TableViewData.getSelectionModel().clearSelection();
        LabelShowMassage.setText("All fields cleared!");
    }

    @javafx.fxml.FXML
    public void handleBackToClubMemberDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubMemberDashboardView.fxml", "Club Member Dashboard");}


}
