package com.example.imtiaz_2520903.model;

import java.io.Serializable;
import java.time.LocalDate;

public class SubmitGuestEntryRequest implements Serializable {
    private String GuestName;
    private String GuestPhone;
    private String GuestID;
    private LocalDate VisitDate;
    private String ArrivalTime;
    private String PurposeOfVisit;
    private String RequestStatus;

    public SubmitGuestEntryRequest(String guestName, String guestPhone, String guestID, LocalDate visitDate, String arrivalTime, String purposeOfVisit, String requestStatus) {
        GuestName = guestName;
        GuestPhone = guestPhone;
        GuestID = guestID;
        VisitDate = visitDate;
        ArrivalTime = arrivalTime;
        PurposeOfVisit = purposeOfVisit;
        RequestStatus = requestStatus;
    }

    public String getGuestName() {
        return GuestName;
    }

    public void setGuestName(String guestName) {
        GuestName = guestName;
    }

    public String getGuestPhone() {
        return GuestPhone;
    }

    public void setGuestPhone(String guestPhone) {
        GuestPhone = guestPhone;
    }

    public String getGuestID() {
        return GuestID;
    }

    public void setGuestID(String guestID) {
        GuestID = guestID;
    }

    public LocalDate getVisitDate() {
        return VisitDate;
    }

    public void setVisitDate(LocalDate visitDate) {
        VisitDate = visitDate;
    }

    public String getArrivalTime() {
        return ArrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        ArrivalTime = arrivalTime;
    }

    public String getPurposeOfVisit() {
        return PurposeOfVisit;
    }

    public void setPurposeOfVisit(String purposeOfVisit) {
        PurposeOfVisit = purposeOfVisit;
    }

    public String getRequestStatus() {
        return RequestStatus;
    }

    public void setRequestStatus(String requestStatus) {
        RequestStatus = requestStatus;
    }

    @Override
    public String toString() {
        return "SubmitGuestEntryRequest{" + "GuestName=" + GuestName + ", " + "GuestPhone=" + GuestPhone + ", " + "GuestID=" + GuestID + ", " + "VisitDate=" + VisitDate + ", " + "ArrivalTime=" + ArrivalTime + ", " + "PurposeOfVisit=" + PurposeOfVisit + ", " + "RequestStatus=" + RequestStatus + "}";
    }
}
