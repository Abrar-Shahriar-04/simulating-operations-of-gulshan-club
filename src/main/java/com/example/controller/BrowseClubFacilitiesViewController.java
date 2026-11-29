package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.AlertUntil;
import com.example.imtiaz_2520903.model.BrowseClubFacilities;
import com.example.imtiaz_2520903.model.ManageClubFacilities;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

public class BrowseClubFacilitiesViewController
{
    @javafx.fxml.FXML
    private TextField TFSearchFacility;
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxFacilityType;
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxAvailability;
    @javafx.fxml.FXML
    private TextArea TAFacilityDetails;
    @javafx.fxml.FXML
    private TableView<BrowseClubFacilities> TableViewData;
    @javafx.fxml.FXML
    private TableColumn<BrowseClubFacilities, String> ColFacilityName;
    @javafx.fxml.FXML
    private TableColumn<BrowseClubFacilities, String> ColFacilityType;
    @javafx.fxml.FXML
    private TableColumn<BrowseClubFacilities, Integer> ColCapacity;
    @javafx.fxml.FXML
    private TableColumn<BrowseClubFacilities, Boolean> ColAvailability;

    @javafx.fxml.FXML
    public void initialize() {
        ComboBoxFacilityType.getItems().addAll("All", "Gym", "Swimming Pool", "Tennis Court", "Restaurant", "Sports Lounge", "Other");
        ComboBoxAvailability.getItems().addAll("All", "Available", "Unavailable");
        ColFacilityName.setCellValueFactory(new PropertyValueFactory<>("FacilityName"));
        ColFacilityType.setCellValueFactory(new PropertyValueFactory<>("FacilityType"));
        ColCapacity.setCellValueFactory(new PropertyValueFactory<>("Capacity"));
        ColAvailability.setCellValueFactory(new PropertyValueFactory<>("Availability"));
    }

    @javafx.fxml.FXML
    public void handleSearchFacilities(ActionEvent actionEvent) {

        TableViewData.getItems().clear();

        File f = new File("Club Facilities.bin");
        if (!f.exists()) {
            AlertUntil.errorAlert("No facility records found!");
            return; }
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            while (true) {
                try {
                    Object obj = ois.readObject();
                    BrowseClubFacilities bf;
                    if (obj instanceof ManageClubFacilities) {
                        ManageClubFacilities saved = (ManageClubFacilities) obj;
                        bf = new BrowseClubFacilities(saved.getFacilityID(), saved.getFacilityName(), saved.getFacilityType(), saved.getCapacity(), saved.isAvailable(), saved.getDescription(), saved.getRules());
                    } else {
                        bf = (BrowseClubFacilities) obj;
                    }
                    boolean nameMatch = TFSearchFacility.getText().isEmpty() || bf.getFacilityName().toLowerCase().contains(TFSearchFacility.getText().toLowerCase());
                    boolean typeMatch = ComboBoxFacilityType.getValue() == null || ComboBoxFacilityType.getValue().equals("All") || bf.getFacilityType().equals(ComboBoxFacilityType.getValue());
                    boolean availabilityMatch = ComboBoxAvailability.getValue() == null || ComboBoxAvailability.getValue().equals("All") || (ComboBoxAvailability.getValue().equals("Available") == bf.isAvailability());
                    if (nameMatch && typeMatch && availabilityMatch) TableViewData.getItems().add(bf);
                } catch (EOFException e) { break; }
            }
            ois.close();
            if (TableViewData.getItems().isEmpty()) {
                AlertUntil.errorAlert("No matching facility found!");}
            else {
                TAFacilityDetails.setText(TableViewData.getItems().get(0).getDescription()  + TableViewData.getItems().get(0).getRules());}

        } catch (Exception e) {
            AlertUntil.errorAlert("File could not be read!");
            e.printStackTrace(); }
    }

    @javafx.fxml.FXML
    public void handleClearSearchFilters(ActionEvent actionEvent) {
        TFSearchFacility.clear();
        ComboBoxFacilityType.setValue(null);
        ComboBoxAvailability.setValue(null);
        TAFacilityDetails.clear();
        TableViewData.getItems().clear();
    }

    @javafx.fxml.FXML
    public void handleBackToClubMemberDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubMemberDashboardView.fxml", "Club Member Dashboard");}








}
