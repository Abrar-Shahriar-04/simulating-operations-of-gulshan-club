package com.gulshanclub.model;

import com.gulshanclub.util.FileManager;

import java.util.*;
import java.util.stream.Collectors;

public class SalaryRecord {
    private String month;
    private String staffId;
    private double basicSalary;
    private int presentDays;
    private double netSalary;

    public SalaryRecord(String month, String staffId, double basicSalary, int presentDays, double netSalary) {
        this.month = month;
        this.staffId = staffId;
        this.basicSalary = basicSalary;
        this.presentDays = presentDays;
        this.netSalary = netSalary;
    }

    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }
    public String getStaffId() { return staffId; }
    public void setStaffId(String staffId) { this.staffId = staffId; }
    public double getBasicSalary() { return basicSalary; }
    public void setBasicSalary(double basicSalary) { this.basicSalary = basicSalary; }
    public int getPresentDays() { return presentDays; }
    public void setPresentDays(int presentDays) { this.presentDays = presentDays; }
    public double getNetSalary() { return netSalary; }
    public void setNetSalary(double netSalary) { this.netSalary = netSalary; }

    /** One line of the text file: fields separated by "|". */
    public String toLine() {
        return String.join("|", String.valueOf(month), String.valueOf(staffId), String.valueOf(basicSalary), String.valueOf(presentDays), String.valueOf(netSalary));
    }

    public static SalaryRecord fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 5) return null;
        try {
            return new SalaryRecord(p[0], p[1], Double.parseDouble(p[2]), Integer.parseInt(p[3]), Double.parseDouble(p[4]));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static List<SalaryRecord> loadAll() {
        List<SalaryRecord> list = new ArrayList<>();
        for (String line : FileManager.readLines(FileManager.SALARY)) {
            SalaryRecord item = fromLine(line);
            if (item != null) list.add(item);
        }
        return list;
    }

    public static void saveAll(List<SalaryRecord> list) {
        FileManager.writeLines(FileManager.SALARY, list.stream().map(SalaryRecord::toLine).collect(Collectors.toList()));
    }
}
