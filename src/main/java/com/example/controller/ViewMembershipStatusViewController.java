package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import com.example.imtiaz_2520903.model.ManageMembershipStatus;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

public class ViewMembershipStatusViewController
{
    @javafx.fxml.FXML
    private Label LabelMembershipType;
    @javafx.fxml.FXML
    private Label LabelStatus;
    @javafx.fxml.FXML
    private Label LabelJoiningDate;
    @javafx.fxml.FXML
    private Label LabelExpiryDate;
    @javafx.fxml.FXML
    private Label LabelMemberID;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleRefreshMembershipStatus(ActionEvent actionEvent) {
        File f = new File("Membership Status.bin");

        if (!f.exists()) {

            AlertUntil.errorAlert("Membership status file not found!");
            return; }

        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));

            boolean found = false;

            while (true) {
                try {
                    ManageMembershipStatus status = (ManageMembershipStatus) ois.readObject();
                    if (status.getMemberID().equals("M001")) {

                        LabelMemberID.setText(status.getMemberID());
                        LabelMembershipType.setText(status.getNewStatus());
                        LabelStatus.setText(status.getNewStatus());
                        LabelJoiningDate.setText("Not available in status record");
                        LabelExpiryDate.setText(String.valueOf(status.getExpiryDate()));

                        found = true;
                    }
                }
                catch (EOFException e) {
                    break;
                }
            }
            ois.close();

            if (!found)

                AlertUntil.errorAlert("No status found for M001!");
        }
        catch (Exception e) {
            AlertUntil.errorAlert("Could not read membership status!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleBackToClubMemberDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubMemberDashboardView.fxml", "Club Member Dashboard");}


}
