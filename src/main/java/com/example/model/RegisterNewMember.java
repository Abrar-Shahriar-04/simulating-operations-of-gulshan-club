package com.example.imtiaz_2520903.model;

import java.io.Serializable;
import java.time.LocalDate;

public class RegisterNewMember implements Serializable {
    private String EnterName, Email, Address, MemberShipType;
    private String EnterPhoneNumber, EmergencyContract;
    private LocalDate JoiningDate;

    public RegisterNewMember(String enterName, String email, String address, String memberShipType,
                             String enterPhoneNumber, String emergencyContract, LocalDate joiningDate) {
        EnterName = enterName;
        Email = email;
        Address = address;
        MemberShipType = memberShipType;
        EnterPhoneNumber = enterPhoneNumber;
        EmergencyContract = emergencyContract;
        JoiningDate = joiningDate;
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

    public String getEnterPhoneNumber() {
        return EnterPhoneNumber;
    }

    public void setEnterPhoneNumber(String enterPhoneNumber) {
        EnterPhoneNumber = enterPhoneNumber;
    }

    public String getEmergencyContract() {
        return EmergencyContract;
    }

    public void setEmergencyContract(String emergencyContract) {
        EmergencyContract = emergencyContract;
    }

    public LocalDate getJoiningDate() {
        return JoiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        JoiningDate = joiningDate;
    }

    @Override
    public String toString() {
        return "RegisterNewMember{" +
                "EnterName='" + EnterName + '\'' +
                ", Email='" + Email + '\'' +
                ", Address='" + Address + '\'' +
                ", MemberShipType='" + MemberShipType + '\'' +
                ", EnterPhoneNumber='" + EnterPhoneNumber + '\'' +
                ", EmergencyContract='" + EmergencyContract + '\'' +
                ", JoiningDate=" + JoiningDate +
                '}';
    }
}
