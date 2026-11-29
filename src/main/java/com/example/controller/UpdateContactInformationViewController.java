package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.AppendableObjectOutputStream;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import com.example.imtiaz_2520903.model.UpdateContactInformation;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

public class UpdateContactInformationViewController
{
    @javafx.fxml.FXML
    private TextField TFEmail;
    @javafx.fxml.FXML
    private TextField TFPhoneNumber;
    @javafx.fxml.FXML
    private TextField TFAddress;
    @javafx.fxml.FXML
    private Label LabelShowMassage;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleSaveUpdatedContactInformation(ActionEvent actionEvent) {
        String email = TFEmail.getText();
        String phone = TFPhoneNumber.getText();
        String address = TFAddress.getText();

        if (email.isEmpty() || phone.isEmpty() || address.isEmpty()) {

            AlertUntil.errorAlert("Please fill up all fields!");
            return;
        }
        UpdateContactInformation contact = new UpdateContactInformation("M001", email, phone, address);

        File f = new File("Updated Contact Information.bin");

        try {
            FileOutputStream fos;
            ObjectOutputStream oos;
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos); }
            oos.writeObject(contact);
            oos.close();
            LabelShowMassage.setText("Contact information saved successfully!");

            AlertUntil.infoAlert("Contact Information Updated!"); }
        catch (Exception e) {
            AlertUntil.errorAlert("File is not save!");
            e.printStackTrace(); }
    }

    @javafx.fxml.FXML
    public void handleClearAllInputField(ActionEvent actionEvent) {
        TFEmail.clear();
        TFPhoneNumber.clear();
        TFAddress.clear();
        LabelShowMassage.setText("All fields cleared!");
    }


    @javafx.fxml.FXML
    public void handleBackToClubMemberDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubMemberDashboardView.fxml", "Club Member Dashboard");}


}
