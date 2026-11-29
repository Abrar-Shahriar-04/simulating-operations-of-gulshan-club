package com.gulshanclub.model;

import com.gulshanclub.util.FileManager;

import java.util.*;
import java.util.stream.Collectors;

public class HygieneLog {
    private String date;
    private String tasks;

    public HygieneLog(String date, String tasks) {
        this.date = date;
        this.tasks = tasks;
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getTasks() { return tasks; }
    public void setTasks(String tasks) { this.tasks = tasks; }

    /** One line of the text file: fields separated by "|". */
    public String toLine() {
        return String.join("|", String.valueOf(date), String.valueOf(tasks));
    }

    public static HygieneLog fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 2) return null;
        try {
            return new HygieneLog(p[0], p[1]);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static List<HygieneLog> loadAll() {
        List<HygieneLog> list = new ArrayList<>();
        for (String line : FileManager.readLines(FileManager.HYGIENE)) {
            HygieneLog item = fromLine(line);
            if (item != null) list.add(item);
        }
        return list;
    }

    public static void saveAll(List<HygieneLog> list) {
        FileManager.writeLines(FileManager.HYGIENE, list.stream().map(HygieneLog::toLine).collect(Collectors.toList()));
    }
}
