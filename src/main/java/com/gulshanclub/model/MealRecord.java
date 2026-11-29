package com.gulshanclub.model;

import com.gulshanclub.util.FileManager;

import java.util.*;
import java.util.stream.Collectors;

public class MealRecord {
    private String date;
    private String category;
    private int count;

    public MealRecord(String date, String category, int count) {
        this.date = date;
        this.category = category;
        this.count = count;
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    /** One line of the text file: fields separated by "|". */
    public String toLine() {
        return String.join("|", String.valueOf(date), String.valueOf(category), String.valueOf(count));
    }

    public static MealRecord fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 3) return null;
        try {
            return new MealRecord(p[0], p[1], Integer.parseInt(p[2]));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static List<MealRecord> loadAll() {
        List<MealRecord> list = new ArrayList<>();
        for (String line : FileManager.readLines(FileManager.MEALS)) {
            MealRecord item = fromLine(line);
            if (item != null) list.add(item);
        }
        return list;
    }

    public static void saveAll(List<MealRecord> list) {
        FileManager.writeLines(FileManager.MEALS, list.stream().map(MealRecord::toLine).collect(Collectors.toList()));
    }
}
