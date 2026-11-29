package com.gulshanclub.model;

import com.gulshanclub.util.FileManager;

import java.util.*;
import java.util.stream.Collectors;

public class ShiftAssignment {
    private String staffId;
    private String workDate;
    private String shift;

    public ShiftAssignment(String staffId, String workDate, String shift) {
        this.staffId = staffId;
        this.workDate = workDate;
        this.shift = shift;
    }

    public String getStaffId() { return staffId; }
    public void setStaffId(String staffId) { this.staffId = staffId; }
    public String getWorkDate() { return workDate; }
    public void setWorkDate(String workDate) { this.workDate = workDate; }
    public String getShift() { return shift; }
    public void setShift(String shift) { this.shift = shift; }

    /** One line of the text file: fields separated by "|". */
    public String toLine() {
        return String.join("|", String.valueOf(staffId), String.valueOf(workDate), String.valueOf(shift));
    }

    public static ShiftAssignment fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 3) return null;
        try {
            return new ShiftAssignment(p[0], p[1], p[2]);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static List<ShiftAssignment> loadAll() {
        List<ShiftAssignment> list = new ArrayList<>();
        for (String line : FileManager.readLines(FileManager.SHIFTS)) {
            ShiftAssignment item = fromLine(line);
            if (item != null) list.add(item);
        }
        return list;
    }

    public static void saveAll(List<ShiftAssignment> list) {
        FileManager.writeLines(FileManager.SHIFTS, list.stream().map(ShiftAssignment::toLine).collect(Collectors.toList()));
    }
}
