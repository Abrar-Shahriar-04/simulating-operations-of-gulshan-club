package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.AppendableObjectOutputStream;
import com.example.imtiaz_2520903.model.SubmitFeedbackOrComplaint;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

import java.time.LocalDate;

public class SubmitFeedbackOrComplaintViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxCategory;
    @javafx.fxml.FXML
    private TextField TFSubject;
    @javafx.fxml.FXML
    private TextArea TADetails;
    @javafx.fxml.FXML
    private TableView<SubmitFeedbackOrComplaint> TableViewData;
    @javafx.fxml.FXML
    private TableColumn<SubmitFeedbackOrComplaint, String> ColSubject;
    @javafx.fxml.FXML
    private TableColumn<SubmitFeedbackOrComplaint, LocalDate> ColSubmittedDate;
    @javafx.fxml.FXML
    private TableColumn<SubmitFeedbackOrComplaint, String> ColSubmissionStatus;
    @javafx.fxml.FXML
    private Label LabelShowMassage;

    @javafx.fxml.FXML
    public void initialize() {
        ComboBoxCategory.getItems().addAll("Feedback", "Complaint", "Suggestion");
        ColSubject.setCellValueFactory(new PropertyValueFactory<>("Subject"));
        ColSubmittedDate.setCellValueFactory(new PropertyValueFactory<>("SubmittedDate"));
        ColSubmissionStatus.setCellValueFactory(new PropertyValueFactory<>("Status"));
    }

    @javafx.fxml.FXML
    public void handleSubmitFeedbackOrComplaint(ActionEvent actionEvent) {


        String category = ComboBoxCategory.getValue();
        String subject = TFSubject.getText();
        String details = TADetails.getText();

        if (category == null || subject.isEmpty() || details.isEmpty()) {

            AlertUntil.errorAlert("Please fill up all fields!");
            return;
        }
        SubmitFeedbackOrComplaint feedback = new SubmitFeedbackOrComplaint("M001", category, subject, details, LocalDate.now(), "Pending");

        File f = new File("Member Feedback.bin");

        try {
            FileOutputStream fos;
            ObjectOutputStream oos;
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos); }

            else { fos = new FileOutputStream(f);

                oos = new ObjectOutputStream(fos); }
            oos.writeObject(feedback);
            oos.close();
            TableViewData.getItems().add(feedback);
            LabelShowMassage.setText("Feedback submitted successfully!"); }

        catch (Exception e) {
            AlertUntil.errorAlert("File is not save!");
            e.printStackTrace(); }
    }


    @javafx.fxml.FXML
    public void handleClearAllInputField(ActionEvent actionEvent) {
        ComboBoxCategory.setValue(null);
        TFSubject.clear();
        TADetails.clear();
        TableViewData.getItems().clear();
        LabelShowMassage.setText("All fields cleared!");
    }

    @javafx.fxml.FXML
    public void handleBackToClubMemberDashBoard(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "ClubMemberDashboardView.fxml", "Club Member Dashboard");

    }





}
