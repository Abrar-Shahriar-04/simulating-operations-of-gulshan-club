package com.example.imtiaz_2520903.model;

import java.io.Serializable;
import java.time.LocalDate;

public class ManageStaffDutySchedule implements Serializable {
    private String StaffID;
    private String StaffName;
    private LocalDate DutyDate;
    private String Department;
    private String Shift;
    private String DutyInstructions;

    public ManageStaffDutySchedule(String staffID, String staffName, LocalDate dutyDate, String department, String shift, String dutyInstructions) {
        StaffID = staffID;
        StaffName = staffName;
        DutyDate = dutyDate;
        Department = department;
        Shift = shift;
        DutyInstructions = dutyInstructions;
    }

    public String getStaffID() {
        return StaffID;
    }

    public void setStaffID(String staffID) {
        StaffID = staffID;
    }

    public String getStaffName() {
        return StaffName;
    }

    public void setStaffName(String staffName) {
        StaffName = staffName;
    }

    public LocalDate getDutyDate() {
        return DutyDate;
    }

    public void setDutyDate(LocalDate dutyDate) {
        DutyDate = dutyDate;
    }

    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String department) {
        Department = department;
    }

    public String getShift() {
        return Shift;
    }

    public void setShift(String shift) {
        Shift = shift;
    }

    public String getDutyInstructions() {
        return DutyInstructions;
    }

    public void setDutyInstructions(String dutyInstructions) {
        DutyInstructions = dutyInstructions;
    }

    @Override
    public String toString() {
        return "ManageStaffDutySchedule{" + "StaffID=" + StaffID + ", " + "StaffName=" + StaffName + ", " + "DutyDate=" + DutyDate + ", " + "Department=" + Department + ", " + "Shift=" + Shift + ", " + "DutyInstructions=" + DutyInstructions + "}";
    }
}
