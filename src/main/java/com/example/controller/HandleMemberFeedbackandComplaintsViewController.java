package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.AppendableObjectOutputStream;
import com.example.imtiaz_2520903.model.HandleMemberFeedbackandComplaints;
import com.example.imtiaz_2520903.model.SubmitFeedbackOrComplaint;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

import java.time.LocalDate;

public class HandleMemberFeedbackandComplaintsViewController
{
    @javafx.fxml.FXML
    private TextArea TAFeedbackDetails;
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxStatus;
    @javafx.fxml.FXML
    private TextArea TAPresidentResponse;
    @javafx.fxml.FXML
    private TableView<HandleMemberFeedbackandComplaints> TableViewData;
    @javafx.fxml.FXML
    private TableColumn<HandleMemberFeedbackandComplaints, String> ColFeedbackID;
    @javafx.fxml.FXML
    private TableColumn<HandleMemberFeedbackandComplaints, String> ColMemberName;
    @javafx.fxml.FXML
    private TableColumn<HandleMemberFeedbackandComplaints, String> ColCategory;
    @javafx.fxml.FXML
    private TableColumn<HandleMemberFeedbackandComplaints, LocalDate> ColSubmittedDate;
    @javafx.fxml.FXML
    private TableColumn<HandleMemberFeedbackandComplaints, String> ColFeedbackStatus;
    @javafx.fxml.FXML
    private Label LabelShowMassage;

    @javafx.fxml.FXML
    public void initialize() {
        ComboBoxStatus.getItems().addAll("Pending", "In Progress", "Resolved", "Rejected");
        ColFeedbackID.setCellValueFactory(new PropertyValueFactory<>("FeedbackID"));
        ColMemberName.setCellValueFactory(new PropertyValueFactory<>("MemberName"));
        ColCategory.setCellValueFactory(new PropertyValueFactory<>("Category"));
        ColSubmittedDate.setCellValueFactory(new PropertyValueFactory<>("SubmittedDate"));
        ColFeedbackStatus.setCellValueFactory(new PropertyValueFactory<>("Status"));
    }

    @javafx.fxml.FXML
    public void handleUpdateComplaintStatus(ActionEvent actionEvent) {

        HandleMemberFeedbackandComplaints selected =
                TableViewData.getSelectionModel().getSelectedItem();

        if (selected == null) {
            AlertUntil.errorAlert("Please select a feedback!");
            return;
        }

        if (ComboBoxStatus.getValue() == null) {
            AlertUntil.errorAlert("Please select status!");
            return;
        }

        selected.setStatus(ComboBoxStatus.getValue());
        selected.setPresidentResponse(TAPresidentResponse.getText());

        File f = new File("Member Feedback.bin");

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

            oos.writeObject(selected);
            oos.close();

            TableViewData.refresh();

            LabelShowMassage.setText("Feedback Updated!");
            AlertUntil.infoAlert("Feedback Status Updated Successfully!");

        } catch (IOException e) {
            AlertUntil.errorAlert("File is not updated!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleClearSelectedFeedback(ActionEvent actionEvent) {
        TAFeedbackDetails.clear();
        TAPresidentResponse.clear();
        ComboBoxStatus.setValue(null);
        TableViewData.getSelectionModel().clearSelection();
        LabelShowMassage.setText("Fields cleared!");
    }

    @javafx.fxml.FXML
    public void handleBackToClubPresidentDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubPresidentDashboardView.fxml", "Club President Dashboard");}


};

