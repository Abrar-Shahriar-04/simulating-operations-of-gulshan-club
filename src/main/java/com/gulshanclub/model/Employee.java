package com.gulshanclub.model;

import com.gulshanclub.util.FileManager;

import java.util.*;
import java.util.stream.Collectors;

public class Employee {
    private String staffId;
    private String fullName;
    private String phone;
    private String department;
    private String joiningDate;

    public Employee(String staffId, String fullName, String phone, String department, String joiningDate) {
        this.staffId = staffId;
        this.fullName = fullName;
        this.phone = phone;
        this.department = department;
        this.joiningDate = joiningDate;
    }

    public String getStaffId() { return staffId; }
    public void setStaffId(String staffId) { this.staffId = staffId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getJoiningDate() { return joiningDate; }
    public void setJoiningDate(String joiningDate) { this.joiningDate = joiningDate; }

    /** One line of the text file: fields separated by "|". */
    public String toLine() {
        return String.join("|", String.valueOf(staffId), String.valueOf(fullName), String.valueOf(phone), String.valueOf(department), String.valueOf(joiningDate));
    }

    public static Employee fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 5) return null;
        try {
            return new Employee(p[0], p[1], p[2], p[3], p[4]);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static List<Employee> loadAll() {
        List<Employee> list = new ArrayList<>();
        for (String line : FileManager.readLines(FileManager.EMPLOYEES)) {
            Employee item = fromLine(line);
            if (item != null) list.add(item);
        }
        return list;
    }

    public static void saveAll(List<Employee> list) {
        FileManager.writeLines(FileManager.EMPLOYEES, list.stream().map(Employee::toLine).collect(Collectors.toList()));
    }

    public static final List<String> DEPARTMENTS =
            Arrays.asList("Kitchen", "Security", "Admin", "Library", "Reception", "Restaurant");

    public static Employee findById(String staffId) {
        for (Employee e : loadAll()) {
            if (e.getStaffId().equals(staffId)) return e;
        }
        return null;
    }
}
