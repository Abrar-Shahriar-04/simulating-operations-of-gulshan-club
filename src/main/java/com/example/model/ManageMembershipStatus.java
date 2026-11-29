package com.example.imtiaz_2520903.model;

import java.io.Serializable;
import java.time.LocalDate;

public class ManageMembershipStatus implements Serializable {
    private String MemberID;
    private String MemberName;
    private String CurrentStatus;
    private String NewStatus;
    private LocalDate ExpiryDate;
    private String Remarks;

    public ManageMembershipStatus(String memberID, String memberName, String currentStatus, String newStatus, LocalDate expiryDate, String remarks) {
        MemberID = memberID;
        MemberName = memberName;
        CurrentStatus = currentStatus;
        NewStatus = newStatus;
        ExpiryDate = expiryDate;
        Remarks = remarks;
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

    public String getCurrentStatus() {
        return CurrentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        CurrentStatus = currentStatus;
    }

    public String getNewStatus() {
        return NewStatus;
    }

    public void setNewStatus(String newStatus) {
        NewStatus = newStatus;
    }

    public LocalDate getExpiryDate() {
        return ExpiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        ExpiryDate = expiryDate;
    }

    public String getRemarks() {
        return Remarks;
    }

    public void setRemarks(String remarks) {
        Remarks = remarks;
    }

    @Override
    public String toString() {
        return "ManageMembershipStatus{" + "MemberID=" + MemberID + ", " + "MemberName=" + MemberName + ", " + "CurrentStatus=" + CurrentStatus + ", " + "NewStatus=" + NewStatus + ", " + "ExpiryDate=" + ExpiryDate + ", " + "Remarks=" + Remarks + "}";
    }
}
