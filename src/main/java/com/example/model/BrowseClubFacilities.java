package com.example.imtiaz_2520903.model;

import java.io.Serializable;

public class BrowseClubFacilities implements Serializable {
    private String FacilityID;
    private String FacilityName;
    private String FacilityType;
    private int Capacity;
    private boolean Availability;
    private String Description;
    private String Rules;

    public BrowseClubFacilities(String facilityID, String facilityName, String facilityType, int capacity, boolean availability, String description, String rules) {
        FacilityID = facilityID;
        FacilityName = facilityName;
        FacilityType = facilityType;
        Capacity = capacity;
        Availability = availability;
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

    public boolean isAvailability() {
        return Availability;
    }

    public void setAvailability(boolean availability) {
        Availability = availability;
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
        return "BrowseClubFacilities{" + "FacilityID=" + FacilityID + ", " + "FacilityName=" + FacilityName + ", " + "FacilityType=" + FacilityType + ", " + "Capacity=" + Capacity + ", " + "Availability=" + Availability + ", " + "Description=" + Description + ", " + "Rules=" + Rules + "}";
    }
}
