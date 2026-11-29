package com.example.imtiaz_2520903.model;

import java.io.Serializable;
import java.time.LocalDate;

public class ViewMembershipStatus implements Serializable {
    private String MemberID;
    private String MembershipType;
    private String Status;
    private LocalDate JoiningDate;
    private LocalDate ExpiryDate;

    public ViewMembershipStatus(String memberID, String membershipType, String status, LocalDate joiningDate, LocalDate expiryDate) {
        MemberID = memberID;
        MembershipType = membershipType;
        Status = status;
        JoiningDate = joiningDate;
        ExpiryDate = expiryDate;
    }

    public String getMemberID() {
        return MemberID;
    }

    public void setMemberID(String memberID) {
        MemberID = memberID;
    }

    public String getMembershipType() {
        return MembershipType;
    }

    public void setMembershipType(String membershipType) {
        MembershipType = membershipType;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public LocalDate getJoiningDate() {
        return JoiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        JoiningDate = joiningDate;
    }

    public LocalDate getExpiryDate() {
        return ExpiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        ExpiryDate = expiryDate;
    }

    @Override
    public String toString() {
        return "ViewMembershipStatus{" + "MemberID=" + MemberID + ", " + "MembershipType=" + MembershipType + ", " + "Status=" + Status + ", " + "JoiningDate=" + JoiningDate + ", " + "ExpiryDate=" + ExpiryDate + "}";
    }
}
