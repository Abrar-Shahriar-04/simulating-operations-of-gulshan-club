package com.example.imtiaz_2520903.model;

import java.io.Serializable;
import java.time.LocalDate;

public class RequestFacilityBooking implements Serializable {
    private String MemberID;
    private String Facility;
    private LocalDate BookingDate;
    private String StartTime;
    private String EndTime;
    private int ParticipantCount;
    private String PurposeOfBooking;
    private String BookingStatus;

    public RequestFacilityBooking(String memberID, String facility, LocalDate bookingDate, String startTime, String endTime, int participantCount, String purposeOfBooking, String bookingStatus) {
        MemberID = memberID;
        Facility = facility;
        BookingDate = bookingDate;
        StartTime = startTime;
        EndTime = endTime;
        ParticipantCount = participantCount;
        PurposeOfBooking = purposeOfBooking;
        BookingStatus = bookingStatus;
    }

    public String getMemberID() {
        return MemberID;
    }

    public void setMemberID(String memberID) {
        MemberID = memberID;
    }

    public String getFacility() {
        return Facility;
    }

    public void setFacility(String facility) {
        Facility = facility;
    }

    public LocalDate getBookingDate() {
        return BookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        BookingDate = bookingDate;
    }

    public String getStartTime() {
        return StartTime;
    }

    public void setStartTime(String startTime) {
        StartTime = startTime;
    }

    public String getEndTime() {
        return EndTime;
    }

    public void setEndTime(String endTime) {
        EndTime = endTime;
    }

    public int getParticipantCount() {
        return ParticipantCount;
    }

    public void setParticipantCount(int participantCount) {
        ParticipantCount = participantCount;
    }

    public String getPurposeOfBooking() {
        return PurposeOfBooking;
    }

    public void setPurposeOfBooking(String purposeOfBooking) {
        PurposeOfBooking = purposeOfBooking;
    }

    public String getBookingStatus() {
        return BookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        BookingStatus = bookingStatus;
    }

    @Override
    public String toString() {
        return "RequestFacilityBooking{" + "MemberID=" + MemberID + ", " + "Facility=" + Facility + ", " + "BookingDate=" + BookingDate + ", " + "StartTime=" + StartTime + ", " + "EndTime=" + EndTime + ", " + "ParticipantCount=" + ParticipantCount + ", " + "PurposeOfBooking=" + PurposeOfBooking + ", " + "BookingStatus=" + BookingStatus + "}";
    }
}
