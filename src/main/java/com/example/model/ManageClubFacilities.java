package com.example.imtiaz_2520903.model;

import java.io.Serializable;

public class ManageClubFacilities implements Serializable {
    private String FacilityID;
    private String FacilityName;
    private String FacilityType;
    private int Capacity;
    private boolean Available;
    private String Description;
    private String Rules;

    public ManageClubFacilities(String facilityID, String facilityName, String facilityType, int capacity, boolean available, String description, String rules) {
        FacilityID = facilityID;
        FacilityName = facilityName;
        FacilityType = facilityType;
        Capacity = capacity;
        Available = available;
        Description = description;
        Rules = rules;
    }

    public String getFacilityID() {
        return FacilityID;
    }

    public void setFacilityID(String facilityID) {
        FacilityID = facilityID;
    }

    public String getFacilityName() {
        return FacilityName;
    }

    public void setFacilityName(String facilityName) {
        FacilityName = facilityName;
    }

    public String getFacilityType() {
        return FacilityType;
    }

    public void setFacilityType(String facilityType) {
        FacilityType = facilityType;
    }

    public int getCapacity() {
        return Capacity;
    }

    public void setCapacity(int capacity) {
        Capacity = capacity;
    }

    public boolean isAvailable() {
        return Available;
    }

    public void setAvailable(boolean available) {
        Available = available;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public String getRules() {
        return Rules;
    }

    public void setRules(String rules) {
        Rules = rules;
    }

    @Override
    public String toString() {
        return "ManageClubFacilities{" + "FacilityID=" + FacilityID + ", " + "FacilityName=" + FacilityName + ", " + "FacilityType=" + FacilityType + ", " + "Capacity=" + Capacity + ", " + "Available=" + Available + ", " + "Description=" + Description + ", " + "Rules=" + Rules + "}";
    }
}
