package com.example.imtiaz_2520903.model;

import java.io.Serializable;

public class UpdateMemberInformation implements Serializable {
    private String MemberID, EnterName, Email, PhoneNumber, Address, MemberShipType;

    public UpdateMemberInformation(String memberID, String enterName, String email, String phoneNumber, String address, String memberShipType) {
        MemberID = memberID;
        EnterName = enterName;
        Email = email;
        PhoneNumber = phoneNumber;
        Address = address;
        MemberShipType = memberShipType;
    }

    public String getMemberID() {
        return MemberID;
    }

    public void setMemberID(String memberID) {
        MemberID = memberID;
    }

    public String getEnterName() {
        return EnterName;
    }

    public void setEnterName(String enterName) {
        EnterName = enterName;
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

    public String getMemberShipType() {
        return MemberShipType;
    }

    public void setMemberShipType(String memberShipType) {
        MemberShipType = memberShipType;
    }

    @Override
    public String toString() {
        return "UpdateMemberInformation{" +
                "MemberID=" + MemberID +
                ", EnterName=" + EnterName +
                ", Email=" + Email +
                ", PhoneNumber=" + PhoneNumber +
                ", Address=" + Address +
                ", MemberShipType=" + MemberShipType +
                "}";
    }
}
