package com.gulshanclub.model;

import com.gulshanclub.util.FileManager;

import java.util.*;
import java.util.stream.Collectors;

public class Attendance {
    private String date;
    private String staffId;
    private boolean present;

    public Attendance(String date, String staffId, boolean present) {
        this.date = date;
        this.staffId = staffId;
        this.present = present;
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getStaffId() { return staffId; }
    public void setStaffId(String staffId) { this.staffId = staffId; }
    public boolean isPresent() { return present; }
    public void setPresent(boolean present) { this.present = present; }

    /** One line of the text file: fields separated by "|". */
    public String toLine() {
        return String.join("|", String.valueOf(date), String.valueOf(staffId), String.valueOf(present));
    }

    public static Attendance fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 3) return null;
        try {
            return new Attendance(p[0], p[1], Boolean.parseBoolean(p[2]));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static List<Attendance> loadAll() {
        List<Attendance> list = new ArrayList<>();
        for (String line : FileManager.readLines(FileManager.ATTENDANCE)) {
            Attendance item = fromLine(line);
            if (item != null) list.add(item);
        }
        return list;
    }

    public static void saveAll(List<Attendance> list) {
        FileManager.writeLines(FileManager.ATTENDANCE, list.stream().map(Attendance::toLine).collect(Collectors.toList()));
    }
}
