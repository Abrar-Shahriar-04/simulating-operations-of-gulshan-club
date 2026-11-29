package com.example.imtiaz_2520903.controller;

import com.example.imtiaz_2520903.commonclass.AlertUntil;
import com.example.imtiaz_2520903.commonclass.AppendableObjectOutputStream;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.model.RegisterNewMember;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;

public class RegisterNewMemberViewController {

    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxMemberShipType;
    @javafx.fxml.FXML
    private DatePicker DatePickerJoiningDate;
    @javafx.fxml.FXML
    private TableColumn<RegisterNewMember, LocalDate> ColJoiningDate;
    @javafx.fxml.FXML
    private Label LabelShowMassage;
    @javafx.fxml.FXML
    private TableView<RegisterNewMember> TableViewRegisterNewMember;
    @javafx.fxml.FXML
    private TableColumn<RegisterNewMember, String> ColMemberShipType;
    @javafx.fxml.FXML
    private TableColumn<RegisterNewMember, String> ColName;
    @javafx.fxml.FXML
    private TextField TFName;
    @javafx.fxml.FXML
    private TableColumn<RegisterNewMember, String> ColPhoneNumber;
    @javafx.fxml.FXML
    private TableColumn<RegisterNewMember, String> ColEmail;
    @javafx.fxml.FXML
    private TextField TFEmail;
    @javafx.fxml.FXML
    private TextField TFAddress;
    @javafx.fxml.FXML
    private TextField TFEmergencyContract;
    @javafx.fxml.FXML
    private TableColumn<RegisterNewMember, String> ColEmergencyContract;
    @javafx.fxml.FXML
    private TextField TFPhoneNumber;

    @javafx.fxml.FXML
    public void initialize() {
        ComboBoxMemberShipType.getItems().addAll("ElitePass", "GoldPass", "NormalPass", "PremiemPass");

        ColJoiningDate.setCellValueFactory(new PropertyValueFactory<>("JoiningDate"));
        ColName.setCellValueFactory(new PropertyValueFactory<>("EnterName"));
        ColPhoneNumber.setCellValueFactory(new PropertyValueFactory<>("EnterPhoneNumber"));
        ColEmail.setCellValueFactory(new PropertyValueFactory<>("Email"));
        ColEmergencyContract.setCellValueFactory(new PropertyValueFactory<>("EmergencyContract"));
        ColMemberShipType.setCellValueFactory(new PropertyValueFactory<>("MemberShipType"));
        loadMemberRecords();
    }

    @javafx.fxml.FXML
    public void handleSaveTheNewMemberRecord(ActionEvent actionEvent) {

        String EnterName = TFName.getText();
        String Email = TFEmail.getText();
        String Address = TFAddress.getText();
        String MemberShipType = ComboBoxMemberShipType.getValue();
        String EnterPhoneNumber = TFPhoneNumber.getText();
        String EmergencyContract = TFEmergencyContract.getText();
        LocalDate JoiningDate = DatePickerJoiningDate.getValue();

        if (EnterName.isEmpty()) {
            AlertUntil.errorAlert("Please Enter Name!");
            return;
        }
        if (Email.isEmpty() || Address.isEmpty() || EnterPhoneNumber.isEmpty() || EmergencyContract.isEmpty()) {
            AlertUntil.errorAlert("Please fill up all fields!");
            return;
        }
        if (MemberShipType == null) {
            AlertUntil.errorAlert("Please Select Membership Type!");
            return;
        }
        if (JoiningDate == null) {
            AlertUntil.errorAlert("Please Select Joining Date!");
            return;
        }

        RegisterNewMember rs = new RegisterNewMember(EnterName, Email, Address, MemberShipType, EnterPhoneNumber, EmergencyContract, JoiningDate);

        File f = new File("Register New Member.bin");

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

            oos.writeObject(rs);
            oos.close();

            TableViewRegisterNewMember.getItems().add(rs);
            LabelShowMassage.setText("Member Saved Successfully!");
            AlertUntil.infoAlert("New Member Registered Successfully!");

        } catch (IOException e) {
            AlertUntil.errorAlert("File is not save!");
            e.printStackTrace();
        }
    }


    private void loadMemberRecords() {
        File f = new File("Register New Member.bin");

        if (!f.exists() ) {
            return;
        }

        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            TableViewRegisterNewMember.getItems().clear();

            while (true) {
                try {
                    RegisterNewMember rs = (RegisterNewMember) ois.readObject();
                    TableViewRegisterNewMember.getItems().add(rs);
                } catch (EOFException e) {
                    break;
                }
            }

            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleClearAllInputField(ActionEvent actionEvent) {
        TFName.clear();
        TFEmail.clear();
        TFAddress.clear();
        TFPhoneNumber.clear();
        TFEmergencyContract.clear();
        ComboBoxMemberShipType.setValue(null);
        DatePickerJoiningDate.setValue(null);
        LabelShowMassage.setText("All fields cleared!");
    }

    @javafx.fxml.FXML
    public void handleBackToClubPresidentDashBoard(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "ClubPresidentDashboardView.fxml", "Club President Dashboard");
    }
}
