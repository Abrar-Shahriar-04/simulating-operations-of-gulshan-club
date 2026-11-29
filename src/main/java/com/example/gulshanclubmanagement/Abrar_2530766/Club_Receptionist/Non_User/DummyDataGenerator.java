package com.example.gulshanclubmanagement.Abrar_2530766.Club_Receptionist.Non_User;

import java.util.ArrayList;

public class DummyDataGenerator {

    private static ArrayList<FacilitySchedule> facilityScheduleList = new ArrayList<>();
    private static ArrayList<DepartmentContact> phoneDirectoryList = new ArrayList<>();
    private static boolean initialized = false;

    public static void initData() {
        if (initialized) {
            return;
        }

        facilityScheduleList.add(new FacilitySchedule("Swimming Pool", "06:00 AM", "10:00 PM"));
        facilityScheduleList.add(new FacilitySchedule("Gymnasium", "06:00 AM", "11:00 PM"));
        facilityScheduleList.add(new FacilitySchedule("Tennis Court", "07:00 AM", "09:00 PM"));
        facilityScheduleList.add(new FacilitySchedule("Main Dining Hall", "12:00 PM", "11:00 PM"));
        facilityScheduleList.add(new FacilitySchedule("Banquet Hall", "10:00 AM", "11:30 PM"));

        phoneDirectoryList.add(new DepartmentContact("Main Reception", "101", "01711-000101"));
        phoneDirectoryList.add(new DepartmentContact("Main Restaurant", "201", "01711-000201"));
        phoneDirectoryList.add(new DepartmentContact("Security Desk", "301", "01711-000301"));
        phoneDirectoryList.add(new DepartmentContact("Valet Parking", "401", "01711-000401"));
        phoneDirectoryList.add(new DepartmentContact("Accounts Office", "501", "01711-000501"));

        initialized = true;
    }

    public static ArrayList<FacilitySchedule> getFacilityScheduleList() {
        initData();
        return facilityScheduleList;
    }

    public static ArrayList<DepartmentContact> getPhoneDirectoryList() {
        initData();
        return phoneDirectoryList;
    }
}