package com.gulshanclub.model;

import com.gulshanclub.util.FileManager;

import java.util.*;
import java.util.stream.Collectors;

public class GroceryRequest {
    private String itemName;
    private double quantity;
    private String unit;
    private String requestDate;

    public GroceryRequest(String itemName, double quantity, String unit, String requestDate) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.unit = unit;
        this.requestDate = requestDate;
    }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) { this.quantity = quantity; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public String getRequestDate() { return requestDate; }
    public void setRequestDate(String requestDate) { this.requestDate = requestDate; }

    /** One line of the text file: fields separated by "|". */
    public String toLine() {
        return String.join("|", String.valueOf(itemName), String.valueOf(quantity), String.valueOf(unit), String.valueOf(requestDate));
    }

    public static GroceryRequest fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 4) return null;
        try {
            return new GroceryRequest(p[0], Double.parseDouble(p[1]), p[2], p[3]);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static List<GroceryRequest> loadAll() {
        List<GroceryRequest> list = new ArrayList<>();
        for (String line : FileManager.readLines(FileManager.GROCERY)) {
            GroceryRequest item = fromLine(line);
            if (item != null) list.add(item);
        }
        return list;
    }

    public static void saveAll(List<GroceryRequest> list) {
        FileManager.writeLines(FileManager.GROCERY, list.stream().map(GroceryRequest::toLine).collect(Collectors.toList()));
    }
}
