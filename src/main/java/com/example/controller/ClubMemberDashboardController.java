package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ClubMemberDashboardController
{

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleViewPersonalProfile(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ViewPersonalProfileView.fxml", "View Personal Profile");}


    @javafx.fxml.FXML
    public void handleUpdateContactInformation(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "UpdateContactInformationView.fxml", "Update Contact Information");}


    @javafx.fxml.FXML
    public void handleViewMembershipStatus(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ViewMembershipStatusView.fxml", "View Membership Status");}

    @javafx.fxml.FXML
    public void handleBrowseClubFacilities(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "BrowseClubFacilitiesView.fxml", "Browse Club Facilities");}

    @javafx.fxml.FXML
    public void handleSubmitGuestEntryRequest(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "SubmitGuestEntryRequestView.fxml", "Submit Guest Entry Request");}


    @javafx.fxml.FXML
    public void handleViewClubNotices(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ViewClubNoticesView.fxml", "View Club Notices");}


    @javafx.fxml.FXML
    public void handleRequestFacilityBooking(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "RequestFacilityBookingView.fxml", "Request Facility Booking");}


    @javafx.fxml.FXML
    public void handleSubmitFeedbackOrComplaint(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "SubmitFeedbackOrComplaintView.fxml", "Submit Feedback or Complaint");}





}
