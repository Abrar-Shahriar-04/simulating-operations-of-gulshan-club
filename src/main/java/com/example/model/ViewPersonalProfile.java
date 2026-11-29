package com.example.imtiaz_2520903.model;

import java.io.Serializable;
import java.time.LocalDate;

public class ViewPersonalProfile implements Serializable {
    private String MemberID;
    private String Name;
    private String Email;
    private String Phone;
    private String Address;
    private String MembershipType;
    private LocalDate JoiningDate;
    private String CurrentStatus;

    public ViewPersonalProfile(String memberID, String name, String email, String phone, String address, String membershipType, LocalDate joiningDate, String currentStatus) {
        MemberID = memberID;
        Name = name;
        Email = email;
        Phone = phone;
        Address = address;
        MembershipType = membershipType;
        JoiningDate = joiningDate;
        CurrentStatus = currentStatus;
    }

    public String getMemberID() {
        return MemberID;
    }

    public void setMemberID(String memberID) {
        MemberID = memberID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {
        Phone = phone;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public String getMembershipType() {
        return MembershipType;
    }

    public void setMembershipType(String membershipType) {
        MembershipType = membershipType;
    }

    public LocalDate getJoiningDate() {
        return JoiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        JoiningDate = joiningDate;
    }

    public String getCurrentStatus() {
        return CurrentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        CurrentStatus = currentStatus;
    }

    @Override
    public String toString() {
        return "ViewPersonalProfile{" + "MemberID=" + MemberID + ", " + "Name=" + Name + ", " + "Email=" + Email + ", " + "Phone=" + Phone + ", " + "Address=" + Address + ", " + "MembershipType=" + MembershipType + ", " + "JoiningDate=" + JoiningDate + ", " + "CurrentStatus=" + CurrentStatus + "}";
    }
}
