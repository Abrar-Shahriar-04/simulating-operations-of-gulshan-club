package com.example.imtiaz_2520903.model;

import java.io.Serializable;
import java.time.LocalDate;

public class HandleMemberFeedbackandComplaints implements Serializable {
    private String FeedbackID;
    private String MemberID;
    private String MemberName;
    private String Category;
    private LocalDate SubmittedDate;
    private String FeedbackDetails;
    private String Status;
    private String PresidentResponse;

    public HandleMemberFeedbackandComplaints(String feedbackID, String memberID, String memberName, String category, LocalDate submittedDate, String feedbackDetails, String status, String presidentResponse) {
        FeedbackID = feedbackID;
        MemberID = memberID;
        MemberName = memberName;
        Category = category;
        SubmittedDate = submittedDate;
        FeedbackDetails = feedbackDetails;
        Status = status;
        PresidentResponse = presidentResponse;
    }

    public String getFeedbackID() {
        return FeedbackID;
    }

    public void setFeedbackID(String feedbackID) {
        FeedbackID = feedbackID;
    }

    public String getMemberID() {
        return MemberID;
    }

    public void setMemberID(String memberID) {
        MemberID = memberID;
    }

    public String getMemberName() {
        return MemberName;
    }

    public void setMemberName(String memberName) {
        MemberName = memberName;
    }

    public String getCategory() {
        return Category;
    }

    public void setCategory(String category) {
        Category = category;
    }

    public LocalDate getSubmittedDate() {
        return SubmittedDate;
    }

    public void setSubmittedDate(LocalDate submittedDate) {
        SubmittedDate = submittedDate;
    }

    public String getFeedbackDetails() {
        return FeedbackDetails;
    }

    public void setFeedbackDetails(String feedbackDetails) {
        FeedbackDetails = feedbackDetails;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getPresidentResponse() {
        return PresidentResponse;
    }

    public void setPresidentResponse(String presidentResponse) {
        PresidentResponse = presidentResponse;
    }

    @Override
    public String toString() {
        return "HandleMemberFeedbackandComplaints{" + "FeedbackID=" + FeedbackID + ", " + "MemberID=" + MemberID + ", " + "MemberName=" + MemberName + ", " + "Category=" + Category + ", " + "SubmittedDate=" + SubmittedDate + ", " + "FeedbackDetails=" + FeedbackDetails + ", " + "Status=" + Status + ", " + "PresidentResponse=" + PresidentResponse + "}";
    }
}
