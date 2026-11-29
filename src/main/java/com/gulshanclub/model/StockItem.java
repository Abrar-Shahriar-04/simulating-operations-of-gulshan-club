package com.gulshanclub.model;

import com.gulshanclub.util.FileManager;

import java.util.*;
import java.util.stream.Collectors;

public class StockItem {
    private String itemId;
    private String name;
    private String category;
    private double quantity;
    private String unit;

    public StockItem(String itemId, String name, String category, double quantity, String unit) {
        this.itemId = itemId;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.unit = unit;
    }

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) { this.quantity = quantity; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    /** One line of the text file: fields separated by "|". */
    public String toLine() {
        return String.join("|", String.valueOf(itemId), String.valueOf(name), String.valueOf(category), String.valueOf(quantity), String.valueOf(unit));
    }

    public static StockItem fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 5) return null;
        try {
            return new StockItem(p[0], p[1], p[2], Double.parseDouble(p[3]), p[4]);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static List<StockItem> loadAll() {
        List<StockItem> list = new ArrayList<>();
        for (String line : FileManager.readLines(FileManager.STOCK)) {
            StockItem item = fromLine(line);
            if (item != null) list.add(item);
        }
        return list;
    }

    public static void saveAll(List<StockItem> list) {
        FileManager.writeLines(FileManager.STOCK, list.stream().map(StockItem::toLine).collect(Collectors.toList()));
    }
}
