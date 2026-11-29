package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.AppendableObjectOutputStream;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import com.example.imtiaz_2520903.model.UpdateMemberInformation;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.io.*;

public class UpdateMemberInformationViewController
{
    @javafx.fxml.FXML
    private TextField TFMemberID;
    @javafx.fxml.FXML
    private TextField TFName;
    @javafx.fxml.FXML
    private TextField TFEmail;
    @javafx.fxml.FXML
    private TextField TFPhoneNumber;
    @javafx.fxml.FXML
    private TextField TFAddress;
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxMemberShipType;
    @javafx.fxml.FXML
    private Label LabelShowMassage;

    @javafx.fxml.FXML
    public void initialize() {
        ComboBoxMemberShipType.getItems().addAll("ElitePass","GoldPass","NormalPass","PremiemPass");
    }

    @javafx.fxml.FXML
    public void handleSearchAndLoadExistingMember(ActionEvent actionEvent) {

        String memberID = TFMemberID.getText();
        if (memberID.isEmpty()) {

            AlertUntil.errorAlert("Please enter Member ID!");
            return; }
        File f = new File("Update Member Information.bin");
        if (!f.exists())

            f = new File("Register New Member.bin");
        if (!f.exists()) {
            AlertUntil.errorAlert("Member file not found!");
            return; }

        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            boolean found = false;
            while (true) {
                try {
                    UpdateMemberInformation m = (UpdateMemberInformation) ois.readObject();

                    if (m.getMemberID().equals(TFMemberID.getText())) {

                        found = true;

                        break; }

                     }
                catch (Exception e) {

                }
            }
                ois.close();
            if (!found)
                AlertUntil.errorAlert("Member not found! RegisterNewMember file does not contain Member ID, so use an UpdateMemberInformation record."); }
        catch (Exception e) {
            AlertUntil.errorAlert("Could not read member file!");
            e.printStackTrace(); }
    }

    @javafx.fxml.FXML
    public void handleSaveUpdatedMemberInformation(ActionEvent actionEvent) {
        String id = TFMemberID.getText();
        String name = TFName.getText();
        String email = TFEmail.getText();
        String phone = TFPhoneNumber.getText();
        String address = TFAddress.getText();
        String type = ComboBoxMemberShipType.getValue();

        if (id.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty() || type == null) {
            AlertUntil.errorAlert("Please fill up all fields!");
            return;
        }
        UpdateMemberInformation member = new UpdateMemberInformation(id, name, email, phone, address, type);
        File f = new File("Update Member Information.bin");

        try {
            FileOutputStream fos;
            ObjectOutputStream oos;
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos); }
            else { fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos); }
            oos.writeObject(member);
            oos.close();
            LabelShowMassage.setText("Updated member information saved!");
        }
        catch (Exception e) {
            AlertUntil.errorAlert("File is not save!");

            e.printStackTrace(); }
    }


    @javafx.fxml.FXML
    public void handleClearTheForm(ActionEvent actionEvent) {
        TFMemberID.clear();
        TFName.clear();
        TFEmail.clear();
        TFPhoneNumber.clear();
        TFAddress.clear();
        ComboBoxMemberShipType.setValue(null);
        LabelShowMassage.setText("All fields cleared!");
    }

    @javafx.fxml.FXML
    public void handleBackToClubPresidentDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubPresidentDashboardView.fxml", "Club President Dashboard");}

}
