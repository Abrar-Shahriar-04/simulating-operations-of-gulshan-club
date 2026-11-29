package com.example.imtiaz_2520903.model;

import java.io.Serializable;
import java.time.LocalDate;

public class SubmitFeedbackOrComplaint implements Serializable {
    private String MemberID;
    private String Category;
    private String Subject;
    private String Details;
    private LocalDate SubmittedDate;
    private String Status;

    public SubmitFeedbackOrComplaint(String memberID, String category, String subject, String details, LocalDate submittedDate, String status) {
        MemberID = memberID;
        Category = category;
        Subject = subject;
        Details = details;
        SubmittedDate = submittedDate;
        Status = status;
    }

    public String getMemberID() {
        return MemberID;
    }

    public void setMemberID(String memberID) {
        MemberID = memberID;
    }

    public String getCategory() {
        return Category;
    }

    public void setCategory(String category) {
        Category = category;
    }

    public String getSubject() {
        return Subject;
    }

    public void setSubject(String subject) {
        Subject = subject;
    }

    public String getDetails() {
        return Details;
    }

    public void setDetails(String details) {
        Details = details;
    }

    public LocalDate getSubmittedDate() {
        return SubmittedDate;
    }

    public void setSubmittedDate(LocalDate submittedDate) {
        SubmittedDate = submittedDate;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    @Override
    public String toString() {
        return "SubmitFeedbackOrComplaint{" + "MemberID=" + MemberID + ", " + "Category=" + Category + ", " + "Subject=" + Subject + ", " + "Details=" + Details + ", " + "SubmittedDate=" + SubmittedDate + ", " + "Status=" + Status + "}";
    }
}
