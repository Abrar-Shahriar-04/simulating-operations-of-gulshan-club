package com.example.imtiaz_2520903.model;

import java.io.Serializable;

public class UpdateContactInformation implements Serializable {
    private String MemberID;
    private String Email;
    private String PhoneNumber;
    private String Address;

    public UpdateContactInformation(String memberID, String email, String phoneNumber, String address) {
        MemberID = memberID;
        Email = email;
        PhoneNumber = phoneNumber;
        Address = address;
    }

    public String getMemberID() {
        return MemberID;
    }

    public void setMemberID(String memberID) {
        MemberID = memberID;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        PhoneNumber = phoneNumber;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    @Override
    public String toString() {
        return "UpdateContactInformation{" + "MemberID=" + MemberID + ", " + "Email=" + Email + ", " + "PhoneNumber=" + PhoneNumber + ", " + "Address=" + Address + "}";
    }
}
