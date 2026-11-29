package com.gulshanclub.model;

import com.gulshanclub.util.FileManager;

import java.util.*;
import java.util.stream.Collectors;

public class FoodItem {
    private String itemId;
    private String name;
    private String category;
    private double price;
    private boolean available;
    private boolean special;
    private double specialPrice;

    public FoodItem(String itemId, String name, String category, double price, boolean available, boolean special, double specialPrice) {
        this.itemId = itemId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.available = available;
        this.special = special;
        this.specialPrice = specialPrice;
    }

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public boolean isSpecial() { return special; }
    public void setSpecial(boolean special) { this.special = special; }
    public double getSpecialPrice() { return specialPrice; }
    public void setSpecialPrice(double specialPrice) { this.specialPrice = specialPrice; }

    /** One line of the text file: fields separated by "|". */
    public String toLine() {
        return String.join("|", String.valueOf(itemId), String.valueOf(name), String.valueOf(category), String.valueOf(price), String.valueOf(available), String.valueOf(special), String.valueOf(specialPrice));
    }

    public static FoodItem fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 7) return null;
        try {
            return new FoodItem(p[0], p[1], p[2], Double.parseDouble(p[3]), Boolean.parseBoolean(p[4]), Boolean.parseBoolean(p[5]), Double.parseDouble(p[6]));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static List<FoodItem> loadAll() {
        List<FoodItem> list = new ArrayList<>();
        for (String line : FileManager.readLines(FileManager.MENU)) {
            FoodItem item = fromLine(line);
            if (item != null) list.add(item);
        }
        return list;
    }

    public static void saveAll(List<FoodItem> list) {
        FileManager.writeLines(FileManager.MENU, list.stream().map(FoodItem::toLine).collect(Collectors.toList()));
    }
}
