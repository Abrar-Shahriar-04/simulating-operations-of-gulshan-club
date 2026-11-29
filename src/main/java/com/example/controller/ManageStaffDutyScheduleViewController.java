package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.AppendableObjectOutputStream;
import com.example.imtiaz_2520903.model.ManageStaffDutySchedule;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

import java.time.LocalDate;
import java.util.ArrayList;

public class ManageStaffDutyScheduleViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxStaffMember;
    @javafx.fxml.FXML
    private DatePicker DatePickerDutyDate;
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxDepartment;
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxShift;
    @javafx.fxml.FXML
    private TextArea TADutyInstructions;
    @javafx.fxml.FXML
    private TableView<ManageStaffDutySchedule> TableViewData;
    @javafx.fxml.FXML
    private TableColumn<ManageStaffDutySchedule, String> ColStaffName;
    @javafx.fxml.FXML
    private TableColumn<ManageStaffDutySchedule, LocalDate> ColDutyDate;
    @javafx.fxml.FXML
    private TableColumn<ManageStaffDutySchedule, String> ColDepartment;
    @javafx.fxml.FXML
    private TableColumn<ManageStaffDutySchedule, String> ColShift;
    @javafx.fxml.FXML
    private Label LabelShowMassage;

    @javafx.fxml.FXML
    public void initialize() {
        ComboBoxDepartment.getItems().addAll("Administration", "Security", "Maintenance", "Reception", "Housekeeping");
        ComboBoxShift.getItems().addAll("Morning", "Evening", "Night");
        ColStaffName.setCellValueFactory(new PropertyValueFactory<>("StaffName"));
        ColDutyDate.setCellValueFactory(new PropertyValueFactory<>("DutyDate"));
        ColDepartment.setCellValueFactory(new PropertyValueFactory<>("Department"));
        ColShift.setCellValueFactory(new PropertyValueFactory<>("Shift"));
    }

    @javafx.fxml.FXML
    public void handleAssignDuty(ActionEvent actionEvent) {


        String StaffName = ComboBoxStaffMember.getValue();
        String Department = ComboBoxDepartment.getValue();
        String Shift = ComboBoxShift.getValue();
        LocalDate DutyDate = DatePickerDutyDate.getValue();
        String Instructions = TADutyInstructions.getText();

        if (StaffName == null || Department == null || Shift == null || DutyDate == null || Instructions.isEmpty()) {

            AlertUntil.errorAlert("Please fill up all fields!");
            return; }
        ManageStaffDutySchedule duty = new ManageStaffDutySchedule(StaffName, StaffName, DutyDate, Department, Shift, Instructions);

        File f = new File("Staff Duty Schedule.bin");

        try {
            FileOutputStream fos; ObjectOutputStream oos;
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos); }

            else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(duty);
            oos.close();

            TableViewData.getItems().add(duty);
            LabelShowMassage.setText("Duty assigned successfully!");
        }
        catch (Exception e)
        { AlertUntil.errorAlert("File is not save!");
            e.printStackTrace(); }
    }

    @javafx.fxml.FXML
    public void handleUpdateDuty(ActionEvent actionEvent) {

        ManageStaffDutySchedule selected = TableViewData.getSelectionModel().getSelectedItem();

        if (selected == null) {

            TableViewData.getItems().clear();

            File savedFile = new File("Staff Duty Schedule.bin");
            if (savedFile.exists()) {
                try {
                    ObjectInputStream read = new ObjectInputStream(new FileInputStream(savedFile));

                    while (true) {

                        try {
                            TableViewData.getItems().add((ManageStaffDutySchedule)

                                    read.readObject());

                        } catch (EOFException e) {

                            break;
                        }
                    }
                    read.close();
                }
                catch (Exception e) {

                    AlertUntil.errorAlert("Could not load duty records!");
                    e.printStackTrace();
                    return; }

            }

            AlertUntil.infoAlert("Duty records loaded. Select one row and click Update again.");
            return;
        }
        if (ComboBoxStaffMember.getValue() == null || DatePickerDutyDate.getValue() == null || ComboBoxDepartment.getValue() == null || ComboBoxShift.getValue() == null) {

            AlertUntil.errorAlert("Please fill up all fields!");
            return;
        }
        try {

            File f = new File("Staff Duty Schedule.bin");

           ArrayList<ManageStaffDutySchedule> list = new ArrayList<>();

           ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));

           while (true) {

               try {

                   list.add((ManageStaffDutySchedule)

                           ois.readObject());
               }
               catch (EOFException e) {
                   break;
               }
           } ois.close();
           for (ManageStaffDutySchedule d : list)
               if (d.getStaffID().equals(selected.getStaffID()) && d.getDutyDate().equals(selected.getDutyDate())) {
                   d.setStaffName(ComboBoxStaffMember.getValue());
                   d.setDutyDate(DatePickerDutyDate.getValue());
                   d.setDepartment(ComboBoxDepartment.getValue());
                   d.setShift(ComboBoxShift.getValue());
                   d.setDutyInstructions(TADutyInstructions.getText());
               }

           ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));
           for (ManageStaffDutySchedule d : list)
               oos.writeObject(d);
           oos.close();
           TableViewData.getItems().setAll(list);
           LabelShowMassage.setText("Duty updated successfully!");
        }
        catch (Exception e)
        { AlertUntil.errorAlert("Could not update duty!");
            e.printStackTrace();
        }
    }


    @javafx.fxml.FXML
    public void handleRemoveDuty(ActionEvent actionEvent) {

        ManageStaffDutySchedule selected = TableViewData.getSelectionModel().getSelectedItem();

        if (selected == null) {
            TableViewData.getItems().clear();

            File savedFile = new File("Staff Duty Schedule.bin");

            if (savedFile.exists()) {

                try {
                    ObjectInputStream read = new ObjectInputStream(new FileInputStream(savedFile));

                    while (true) {

                        try {
                            TableViewData.getItems().add((ManageStaffDutySchedule)

                                    read.readObject());

                        }
                        catch (EOFException e)
                        {
                            break;
                        }
                    }
                    read.close();

                }
                catch (Exception e) {

                    AlertUntil.errorAlert("Could not load duty records!");

                    e.printStackTrace();
                    return; }
            }
            AlertUntil.infoAlert("Duty records loaded. Select one row and click Remove again.");
            return;
        }
        try {

            File f = new File("Staff Duty Schedule.bin");

          ArrayList<ManageStaffDutySchedule> list = new ArrayList<>();

          ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));

          while (true) {
              try {
                  ManageStaffDutySchedule d = (ManageStaffDutySchedule) ois.readObject();

                  if (!(d.getStaffID().equals(selected.getStaffID()) && d.getDutyDate().equals(selected.getDutyDate())))
                      list.add(d);
              }
              catch (EOFException e) {

                  break;
              }
          } ois.close();

          ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));
          for (ManageStaffDutySchedule d : list)

              oos.writeObject(d);
          oos.close();
          TableViewData.getItems().setAll(list);
          LabelShowMassage.setText("Duty removed successfully!");
        }
        catch (Exception e) {
            AlertUntil.errorAlert("Could not remove duty!"); e.printStackTrace(); }
    }

    @javafx.fxml.FXML
    public void handleClearAllInputField(ActionEvent actionEvent) {


        ComboBoxStaffMember.setValue(null);
        DatePickerDutyDate.setValue(null);
        ComboBoxDepartment.setValue(null);
        ComboBoxShift.setValue(null);
        TADutyInstructions.clear();
        TableViewData.getItems().clear();
        LabelShowMassage.setText("All fields cleared!");
    }


    @javafx.fxml.FXML
    public void handleBackToClubPresidentDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubPresidentDashboardView.fxml", "Club President Dashboard");}


}
