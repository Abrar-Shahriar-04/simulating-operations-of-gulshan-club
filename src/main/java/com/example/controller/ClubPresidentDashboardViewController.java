package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ClubPresidentDashboardViewController
{

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleRegisterNewMember(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "RegisterNewMemberView.fxml", "Register New Member");}


    @javafx.fxml.FXML
    public void handleUpdateMemberInformation(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "UpdateMemberInformationView.fxml", "Update Member Information");}


    @javafx.fxml.FXML
    public void handleManageMembershipStatus(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "ManageMembershipStatusView.fxml", "Manage Membership Status");
    }


    @javafx.fxml.FXML
    public void handleManageClubFacilities(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ManageClubFacilitiesView.fxml", "Manage Club Facilities");}


    @javafx.fxml.FXML
    public void handleManageStaffDutySchedule(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ManageStaffDutyScheduleView.fxml", "Manage Staff Duty Schedule");}

    @javafx.fxml.FXML
    public void handlePublishClubNotice(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "PublishClubNoticeView.fxml", "Publish Club Notice");}


    @javafx.fxml.FXML
    public void handleMembershipActivityReport(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "MembershipandActivityReportView.fxml", "Membership and Activity Report");
    }

    @javafx.fxml.FXML
    public void handleFeedbackAndComplaints(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "HandleMemberFeedbackandComplaintsView.fxml", "Handle Member Feedback and Complaints");
    }



}
