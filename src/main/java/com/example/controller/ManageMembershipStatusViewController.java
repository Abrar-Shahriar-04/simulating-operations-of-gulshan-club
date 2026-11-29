package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import com.example.imtiaz_2520903.model.ManageMembershipStatus;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ManageMembershipStatusViewController
{
    @javafx.fxml.FXML
    private TextField TFMemberID;
    @javafx.fxml.FXML
    private Label LabelMemberName;
    @javafx.fxml.FXML
    private Label LabelCurrentStatus;
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxStatus;
    @javafx.fxml.FXML
    private DatePicker DatePickerExpiryDate;
    @javafx.fxml.FXML
    private TextArea TARemarks;
    @javafx.fxml.FXML
    private Label LabelShowMassage;

    @javafx.fxml.FXML
    public void initialize() {

        ComboBoxStatus.getItems().addAll("Active", "Suspended", "Expired", "Pending");
    }

    @javafx.fxml.FXML
    public void handleSearchMember(ActionEvent actionEvent) {
        String id = TFMemberID.getText();
        if (id.isEmpty()) { AlertUntil.errorAlert("Please enter Member ID!");
            return; }
        File f = new File("Membership Status.bin");
        if (!f.exists()) { AlertUntil.errorAlert("Membership status file not found!");
            return; }
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            boolean found = false;
            while (true) {
                try {
                    ManageMembershipStatus m = (ManageMembershipStatus) ois.readObject();
                    if (m.getMemberID().equalsIgnoreCase(id)) { LabelMemberName.setText(m.getMemberName());
                        LabelCurrentStatus.setText(m.getCurrentStatus());
                        ComboBoxStatus.setValue(m.getNewStatus());
                        DatePickerExpiryDate.setValue(m.getExpiryDate());
                        TARemarks.setText(m.getRemarks());
                        found = true;
                        break; } }
                catch (EOFException e) {
                    break;
                }
            }
            ois.close();
            if (!found)
                AlertUntil.errorAlert("Member status not found!"); }
        catch (Exception e)
        { AlertUntil.errorAlert("Could not read membership file!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleSaveMembershipStatus(ActionEvent actionEvent) {

        String id = TFMemberID.getText();
        String name = LabelMemberName.getText();
        String current = LabelCurrentStatus.getText();
        String status = ComboBoxStatus.getValue();



        LocalDate expiry = DatePickerExpiryDate.getValue();
        String remarks = TARemarks.getText();

        if (id.isEmpty() || name.isEmpty() || status == null || expiry == null || remarks.isEmpty()) {

            AlertUntil.errorAlert("Please search a member and fill up all fields!");
            return; }
        ManageMembershipStatus m = new ManageMembershipStatus(id, name, current, status, expiry, remarks);
        File f = new File("Membership Status.bin");

        try {

            ArrayList<ManageMembershipStatus> list = new ArrayList<>();
            if (f.exists()) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));

                while (true) {

                    try {
                        list.add((ManageMembershipStatus) ois.readObject()); }
                    catch (EOFException e) {
                        break; }
                }
                ois.close();
            }
            boolean updated = false;
            for (ManageMembershipStatus old : list)

                if (old.getMemberID().equals(id)) {
                    old.setCurrentStatus(current);
                    old.setNewStatus(status);
                    old.setExpiryDate(expiry);
                    old.setRemarks(remarks);
                    updated = true; }
            if (!updated) list.add(m);
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));
            for (ManageMembershipStatus item : list)
                oos.writeObject(item);
            oos.close();
            LabelShowMassage.setText("Membership status saved!"); }
        catch (Exception e) {
            AlertUntil.errorAlert("Could not save membership status!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleClearAllInputField(ActionEvent actionEvent) {
        TFMemberID.clear();
        LabelMemberName.setText("");
        LabelCurrentStatus.setText("");
        ComboBoxStatus.setValue(null);
        DatePickerExpiryDate.setValue(null);
        TARemarks.clear();
        LabelShowMassage.setText("All fields cleared!");
    }

    @javafx.fxml.FXML
    public void handleBackToClubPresidentDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubPresidentDashboardView.fxml", "Club President Dashboard");}


}
