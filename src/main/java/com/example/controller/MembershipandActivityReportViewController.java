package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.model.MembershipandActivityReport;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import com.example.imtiaz_2520903.model.RegisterNewMember;
import com.example.imtiaz_2520903.model.RequestFacilityBooking;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;

public class MembershipandActivityReportViewController
{
    @javafx.fxml.FXML
    private DatePicker DatePickerStartDate;
    @javafx.fxml.FXML
    private DatePicker DatePickerEndDate;
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxReportType;
    @javafx.fxml.FXML
    private Label LabelTotalMembers;
    @javafx.fxml.FXML
    private Label LabelActiveMembers;
    @javafx.fxml.FXML
    private Label LabelBookingTotals;
    @javafx.fxml.FXML
    private TableView<MembershipandActivityReport> TableViewData;
    @javafx.fxml.FXML
    private TableColumn<MembershipandActivityReport, String> ColMetricCategory;
    @javafx.fxml.FXML
    private TableColumn<MembershipandActivityReport, Integer> ColCountValue;
    @javafx.fxml.FXML
    private TableColumn<MembershipandActivityReport, String> ColDetails;
    @javafx.fxml.FXML
    private Label LabelShowMassage;

    @javafx.fxml.FXML
    public void initialize() {
        ComboBoxReportType.getItems().addAll("Membership", "Facility Booking", "Member Activity", "Summary");
        ColMetricCategory.setCellValueFactory(new PropertyValueFactory<>("MetricCategory"));
        ColCountValue.setCellValueFactory(new PropertyValueFactory<>("CountValue"));
        ColDetails.setCellValueFactory(new PropertyValueFactory<>("Details"));
    }

    @javafx.fxml.FXML
    public void handleGenerateReport(ActionEvent actionEvent) {
        }

    @javafx.fxml.FXML
    public void handleClearReportFilters(ActionEvent actionEvent) {
        DatePickerStartDate.setValue(null);
        DatePickerEndDate.setValue(null);
        ComboBoxReportType.setValue(null);
        LabelTotalMembers.setText("0");
        LabelActiveMembers.setText("0");
        LabelBookingTotals.setText("0");
        TableViewData.getItems().clear();
        LabelShowMassage.setText("Report filters cleared!");
    }


    @javafx.fxml.FXML
    public void handleBackToClubPresidentDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubPresidentDashboardView.fxml", "Club President Dashboard");}


}
