package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.model.ViewClubNotices;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import com.example.imtiaz_2520903.model.PublishClubNotice;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

import java.time.LocalDate;

public class ViewClubNoticesViewController
{
    @javafx.fxml.FXML
    private TextField TFSearchNotice;
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxNoticeCategory;
    @javafx.fxml.FXML
    private TextArea TANoticeDetails;
    @javafx.fxml.FXML
    private TableView<ViewClubNotices> TableViewData;
    @javafx.fxml.FXML
    private TableColumn<ViewClubNotices, String> ColNoticeTitle;
    @javafx.fxml.FXML
    private TableColumn<ViewClubNotices, String> ColNoticeCategory;
    @javafx.fxml.FXML
    private TableColumn<ViewClubNotices, LocalDate> ColPublishDate;
    @javafx.fxml.FXML
    private TableColumn<ViewClubNotices, Boolean> ColImportant;

    @javafx.fxml.FXML
    public void initialize() {
        ComboBoxNoticeCategory.getItems().addAll("All", "General", "Event", "Facility", "Urgent");
        ColNoticeTitle.setCellValueFactory(new PropertyValueFactory<>("NoticeTitle"));
        ColNoticeCategory.setCellValueFactory(new PropertyValueFactory<>("Category"));
        ColPublishDate.setCellValueFactory(new PropertyValueFactory<>("PublishDate"));
        ColImportant.setCellValueFactory(new PropertyValueFactory<>("Important"));
    }


    @javafx.fxml.FXML
    public void handleClearSearchFilters(ActionEvent actionEvent) {

        TFSearchNotice.clear();
        ComboBoxNoticeCategory.setValue(null);
        TANoticeDetails.clear();
        TableViewData.getItems().clear();
    }

    @javafx.fxml.FXML
    public void handleBackToClubMemberDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubMemberDashboardView.fxml", "Club Member Dashboard");}


}
