package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.AppendableObjectOutputStream;
import com.example.imtiaz_2520903.model.ManageClubFacilities;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.ArrayList;

public class ManageClubFacilitiesViewController
{
    @javafx.fxml.FXML
    private TextField TFFacilityName;
    @javafx.fxml.FXML
    private TextField TFCapacity;
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxFacilityType;
    @javafx.fxml.FXML
    private CheckBox CheckBoxAvailable;
    @javafx.fxml.FXML
    private TextArea TADescriptionRules;
    @javafx.fxml.FXML
    private TableView<ManageClubFacilities> TableViewData;
    @javafx.fxml.FXML
    private TableColumn<ManageClubFacilities, String> ColFacilityID;
    @javafx.fxml.FXML
    private TableColumn<ManageClubFacilities, String> ColFacilityName;
    @javafx.fxml.FXML
    private TableColumn<ManageClubFacilities, String> ColFacilityType;
    @javafx.fxml.FXML
    private TableColumn<ManageClubFacilities, Boolean> ColAvailability;
    @javafx.fxml.FXML
    private Label LabelShowMassage;

    @javafx.fxml.FXML
    public void initialize() {
        ComboBoxFacilityType.getItems().addAll("Gym", "Swimming Pool", "Tennis Court", "Restaurant", "Sports Lounge", "Other");
        ColFacilityID.setCellValueFactory(new PropertyValueFactory<>("FacilityID"));
        ColFacilityName.setCellValueFactory(new PropertyValueFactory<>("FacilityName"));
        ColFacilityType.setCellValueFactory(new PropertyValueFactory<>("FacilityType"));
        ColAvailability.setCellValueFactory(new PropertyValueFactory<>("Available"));
    }

    @javafx.fxml.FXML
    public void handleAddNewFacility(ActionEvent actionEvent) {
        String FacilityName = TFFacilityName.getText();
        String FacilityType = ComboBoxFacilityType.getValue();
        String CapacityText = TFCapacity.getText();
        String Description = TADescriptionRules.getText();


        if (FacilityName.isEmpty() || CapacityText.isEmpty() || Description.isEmpty()) {

            AlertUntil.errorAlert("Please fill up all fields!");
            return; }
        if (FacilityType == null) {

            AlertUntil.errorAlert("Please select facility type!");
            return; }
        int Capacity;
        try { Capacity = Integer.parseInt(CapacityText); }

        catch (NumberFormatException e) {

            AlertUntil.errorAlert("Enter valid capacity!");
            return; }
        if (Capacity <= 0) {

            AlertUntil.errorAlert("Capacity must be greater than zero!");

            return;
        }

        String FacilityID = "F001";
           FacilityID = "F" + (TableViewData.getItems());

        ManageClubFacilities mf = new ManageClubFacilities(FacilityID, FacilityName, FacilityType, Capacity, CheckBoxAvailable.isSelected(), Description, Description);
        File f = new File("Club Facilities.bin");


        try {
            FileOutputStream fos; ObjectOutputStream oos;
            if (f.exists()) {
                fos = new FileOutputStream(f, true);

                oos = new AppendableObjectOutputStream(fos);
            }
            else { fos = new FileOutputStream(f);

                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(mf);
            oos.close();
            fos.close();

            TableViewData.getItems().add(mf);
            LabelShowMassage.setText("Facility saved successfully!");
            AlertUntil.infoAlert("Facility Added Successfully!");
        }
        catch (Exception e) {
            AlertUntil.errorAlert("File is not save!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleUpdateSelectedFacility(ActionEvent actionEvent) {
        ManageClubFacilities selected = TableViewData.getSelectionModel().getSelectedItem();
        if (selected == null) {
            TableViewData.getItems().clear();


            File savedFile = new File("Club Facilities.bin");
            if (savedFile.exists()) {
                try { ObjectInputStream read = new ObjectInputStream(new FileInputStream(savedFile));

                    while (true) {
                        try {
                            TableViewData.getItems().add((ManageClubFacilities) read.readObject());
                        }
                        catch (EOFException e) {
                            break; }
                    }
                    read.close(); }
                catch (Exception e) {
                    AlertUntil.errorAlert("Could not load facility records!");
                    e.printStackTrace();
                    return; }
            }
            AlertUntil.infoAlert("Facility records loaded. Select one facility and click Update again.");
            return;
        }
        if (TFFacilityName.getText().isEmpty() || TFCapacity.getText().isEmpty() || ComboBoxFacilityType.getValue() == null) {
            AlertUntil.errorAlert("Please fill up all fields!");
            return; }
        try {
            int capacity = Integer.parseInt(TFCapacity.getText());
            File f = new File("Club Facilities.bin");
            ArrayList<ManageClubFacilities> Facilitieslist = new ArrayList<>();

            if (f.exists()) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
                while (true) {
                    try {
                        Facilitieslist.add((ManageClubFacilities) ois.readObject()); }
                    catch (EOFException e) {
                        break; } }
                ois.close(); }

            for (ManageClubFacilities item : Facilitieslist)


                if (item.getFacilityID().equals(selected.getFacilityID())) {
                    item.setFacilityName(TFFacilityName.getText());
                    item.setFacilityType(ComboBoxFacilityType.getValue());
                    item.setCapacity(capacity);
                    item.setAvailable(CheckBoxAvailable.isSelected());
                    item.setDescription(TADescriptionRules.getText());
                    item.setRules(TADescriptionRules.getText()); }

            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));

            for (ManageClubFacilities item : Facilitieslist)
                oos.writeObject(item);
            oos.close();

            TableViewData.getItems().clear();
            TableViewData.getItems().addAll(Facilitieslist);
            LabelShowMassage.setText("Facility updated successfully!");

        } catch (Exception e) {
            AlertUntil.errorAlert("Could not update facility!");
            e.printStackTrace(); }
    }

    @javafx.fxml.FXML
    public void handleDeleteSelectedFacility(ActionEvent actionEvent) {

        ManageClubFacilities selected = TableViewData.getSelectionModel().getSelectedItem();

        if (selected == null) {
            TableViewData.getItems().clear();

            File savedFile = new File("Club Facilities.bin");
            if (savedFile.exists()) {

                try {
                    ObjectInputStream read = new ObjectInputStream(new FileInputStream(savedFile));

                    while (true) {

                        try { TableViewData.getItems().add((ManageClubFacilities) read.readObject()); }

                        catch (EOFException e) {
                            break; }
                    }
                    read.close(); }

                catch (Exception e) {
                    AlertUntil.errorAlert("Could not load facility records!");
                    e.printStackTrace();
                    return; }
            }
            AlertUntil.infoAlert("Facility records loaded. Select one facility and click Delete again.");
            return;
        }
        try {
            File f = new File("Club Facilities.bin");

           ArrayList<ManageClubFacilities> list = new ArrayList<>();


            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));

            while (true) {

                try {
                    ManageClubFacilities item = (ManageClubFacilities) ois.readObject();
                    if (!item.getFacilityID().equals(selected.getFacilityID())) list.add(item);

                }
                catch (EOFException e) {
                    break;
                }
            }
            ois.close();
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));

            for (ManageClubFacilities item : list) oos.writeObject(item);

            oos.close();
            TableViewData.getItems().setAll(list);
            LabelShowMassage.setText("Facility deleted successfully!");


        } catch (Exception e) {
            AlertUntil.errorAlert("Could not delete facility!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleClearAllInputField(ActionEvent actionEvent) {
        TFFacilityName.clear();
        TFCapacity.clear();
        ComboBoxFacilityType.setValue(null);
        CheckBoxAvailable.setSelected(false);
        TADescriptionRules.clear();
        TableViewData.getItems().clear();
        LabelShowMassage.setText("All fields cleared!");
    }

    @javafx.fxml.FXML
    public void handleBackToClubPresidentDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubPresidentDashboardView.fxml", "Club President Dashboard");}

}
