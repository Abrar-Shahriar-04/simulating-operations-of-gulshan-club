package com.example.gulshanclubmanagement.Abrar_2530766.Club_Receptionist.Controller;

import com.example.gulshanclubmanagement.Abrar_2530766.Club_Receptionist.Non_User.DummyDataGenerator;
import com.example.gulshanclubmanagement.Abrar_2530766.Club_Receptionist.Non_User.FacilitySchedule;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class FacilityScheduleController {

    @FXML
    private TextField facilityField;

    @FXML
    private TextField openingField;

    @FXML
    private TextField closingField;

    @FXML
    private TableView<FacilitySchedule> scheduleTable;

    @FXML
    private TableColumn<FacilitySchedule, String> colFacility;

    @FXML
    private TableColumn<FacilitySchedule, String> colOpening;

    @FXML
    private TableColumn<FacilitySchedule, String> colClosing;

    private final ObservableList<FacilitySchedule> scheduleList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colFacility.setCellValueFactory(new PropertyValueFactory<>("facilityName"));
        colOpening.setCellValueFactory(new PropertyValueFactory<>("openingHours"));
        colClosing.setCellValueFactory(new PropertyValueFactory<>("closingHours"));

        scheduleList.addAll(DummyDataGenerator.getFacilityScheduleList());
        scheduleTable.setItems(scheduleList);
    }

    public void handleRowSelect(MouseEvent event) {
        FacilitySchedule selected = scheduleTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            facilityField.setText(selected.getFacilityName());
            openingField.setText(selected.getOpeningHours());
            closingField.setText(selected.getClosingHours());
        }
    }

    public void addFacility(ActionEvent event) {
        String name = facilityField.getText();
        String opening = openingField.getText();
        String closing = closingField.getText();

        if (name.isEmpty() || opening.isEmpty() || closing.isEmpty()) {
            return;
        }

        FacilitySchedule item = new FacilitySchedule(name, opening, closing);
        scheduleList.add(item);
        syncToDummyClass();
        clearFields();
    }

    public void updateFacility(ActionEvent event) {
        FacilitySchedule selected = scheduleTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }

        String name = facilityField.getText();
        String opening = openingField.getText();
        String closing = closingField.getText();

        if (!name.isEmpty()) {
            selected.setFacilityName(name);
        }
        if (!opening.isEmpty()) {
            selected.setOpeningHours(opening);
        }
        if (!closing.isEmpty()) {
            selected.setClosingHours(closing);
        }

        scheduleTable.refresh();
        syncToDummyClass();
        clearFields();
    }

    public void deleteFacility(ActionEvent event) {
        FacilitySchedule selected = scheduleTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            scheduleList.remove(selected);
            syncToDummyClass();
            clearFields();
        }
    }

    private void syncToDummyClass() {
        ArrayList<FacilitySchedule> stored = DummyDataGenerator.getFacilityScheduleList();
        stored.clear();
        stored.addAll(scheduleList);
    }

    private void clearFields() {
        facilityField.clear();
        openingField.clear();
        closingField.clear();
    }

    public void backToDashboard(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/gulshanclubmanagement/Abrar_2530766/Club_Receptionist/receptionist_dashboard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}