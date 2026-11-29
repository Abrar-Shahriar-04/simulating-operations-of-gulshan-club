package com.gulshanclub.model;

import com.gulshanclub.util.FileManager;

import java.util.*;
import java.util.stream.Collectors;

public class Order {
    private String orderId;
    private String tableNo;
    private String items;
    private String status;

    public Order(String orderId, String tableNo, String items, String status) {
        this.orderId = orderId;
        this.tableNo = tableNo;
        this.items = items;
        this.status = status;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public String getTableNo() { return tableNo; }
    public void setTableNo(String tableNo) { this.tableNo = tableNo; }
    public String getItems() { return items; }
    public void setItems(String items) { this.items = items; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    /** One line of the text file: fields separated by "|". */
    public String toLine() {
        return String.join("|", String.valueOf(orderId), String.valueOf(tableNo), String.valueOf(items), String.valueOf(status));
    }

    public static Order fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 4) return null;
        try {
            return new Order(p[0], p[1], p[2], p[3]);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static List<Order> loadAll() {
        List<Order> list = new ArrayList<>();
        for (String line : FileManager.readLines(FileManager.ORDERS)) {
            Order item = fromLine(line);
            if (item != null) list.add(item);
        }
        return list;
    }

    public static void saveAll(List<Order> list) {
        FileManager.writeLines(FileManager.ORDERS, list.stream().map(Order::toLine).collect(Collectors.toList()));
    }
}
