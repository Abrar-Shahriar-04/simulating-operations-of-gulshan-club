package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import com.example.imtiaz_2520903.model.RegisterNewMember;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

public class ViewPersonalProfileViewController
{
    @javafx.fxml.FXML
    private Label LabelName;
    @javafx.fxml.FXML
    private Label LabelMemberID;
    @javafx.fxml.FXML
    private Label LabelEmail;
    @javafx.fxml.FXML
    private Label LabelPhone;
    @javafx.fxml.FXML
    private Label LabelAddress;
    @javafx.fxml.FXML
    private Label LabelMembershipType;
    @javafx.fxml.FXML
    private Label LabelJoiningDate;
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxMemberShipType;
    @javafx.fxml.FXML
    private TextField TfName;
    @javafx.fxml.FXML
    private DatePicker DatePickerJoiningDate;
    @javafx.fxml.FXML
    private TextField TFId;
    @javafx.fxml.FXML
    private TextField TFPhone;
    @javafx.fxml.FXML
    private TextField TFEmail;
    @javafx.fxml.FXML
    private TextField TFAddress;

    @javafx.fxml.FXML
    public void initialize() {

        ComboBoxMemberShipType.getItems().addAll("elitePass","goldPass","FokinniPass");
    }

    @javafx.fxml.FXML
    public void handleRefreshProfile(ActionEvent actionEvent) {
        File f = new File("Register New Member.bin");

        if (!f.exists()) {

            AlertUntil.errorAlert("Member file not found!");
            return; }
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            boolean found = false;
            while (true) {

                try {

                    RegisterNewMember member = (RegisterNewMember) ois.readObject();
                    LabelName.setText(member.getEnterName());
                    LabelEmail.setText(member.getEmail());
                    LabelPhone.setText(member.getEnterPhoneNumber());
                    LabelAddress.setText(member.getAddress());
                    LabelMembershipType.setText(member.getMemberShipType());
                    LabelJoiningDate.setText(String.valueOf(member.getJoiningDate()));
                    LabelMemberID.setText("M001");
                    found = true;
                    break;
                }
                catch (EOFException e) {
                    break;
                }
            }
            ois.close();
            if (!found)
                AlertUntil.errorAlert("No member profile found!");
        }

        catch (Exception e) {
            AlertUntil.errorAlert("Could not read member profile!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleBackToClubMemberDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubMemberDashboardView.fxml", "Club Member Dashboard");}


}
