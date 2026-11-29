package com.gulshanclub.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Simple text-file storage. All files live in the "data" folder next to the project. */
public final class FileManager {
    public static final String DIR = "data";
    public static final String USERS = "users.txt";
    public static final String STOCK = "stock.txt";
    public static final String MENU = "menu.txt";
    public static final String HYGIENE = "hygiene_log.txt";
    public static final String GROCERY = "grocery_requests.txt";
    public static final String SHIFTS = "duty_roster.txt";
    public static final String MEALS = "meal_data.txt";
    public static final String ORDERS = "orders.txt";
    public static final String EMPLOYEES = "employees.txt";
    public static final String ATTENDANCE = "attendance.txt";
    public static final String LEAVES = "leaves.txt";
    public static final String SALARY = "salary_records.txt";
    public static final String PAYROLL_EXPORT = "payroll_summary.txt";

    private FileManager() {}

    /** Creates the data folder and seeds sample data the first time the app runs. */
    public static void init() {
        try {
            Files.createDirectories(Paths.get(DIR));
        } catch (IOException e) {
            throw new RuntimeException("Cannot create data folder", e);
        }
        seed(USERS,
                "1001|Kitchen Manager|kitchen123|KITCHEN_MANAGER",
                "2001|HR Manager|hr123|HR_MANAGER");
        seed(STOCK,
                "S01|Rice|Grains|50.0|kg", "S02|Chicken|Meat|25.0|kg", "S03|Beef|Meat|18.0|kg",
                "S04|Cooking Oil|Oil|30.0|litre", "S05|Onion|Vegetables|40.0|kg",
                "S06|Tomato|Vegetables|22.0|kg", "S07|Milk|Dairy|35.0|litre",
                "S08|Flour|Grains|45.0|kg", "S09|Fish|Seafood|15.0|kg");
        seed(MENU,
                "M01|Chicken Biryani|Main Course|350.0|true|false|0.0",
                "M02|Beef Tehari|Main Course|380.0|true|false|0.0",
                "M03|Grilled Fish|Main Course|520.0|true|false|0.0",
                "M04|Chicken Soup|Starter|220.0|true|false|0.0",
                "M05|Caesar Salad|Starter|250.0|true|false|0.0",
                "M06|Firni|Dessert|120.0|true|false|0.0",
                "M07|Fresh Lime Soda|Beverage|90.0|true|false|0.0");
        seed(ORDERS,
                "O101|Table 3|2 x Chicken Biryani|Pending",
                "O102|Table 7|1 x Grilled Fish, 1 x Caesar Salad|Cooking",
                "O103|Table 1|3 x Fresh Lime Soda|Pending",
                "O104|Table 5|1 x Beef Tehari|Pending");
        seed(MEALS,
                "2026-11-27|Main Course|45", "2026-11-27|Main Course|20", "2026-11-27|Starter|30",
                "2026-11-27|Dessert|22", "2026-11-27|Beverage|60",
                "2026-11-26|Main Course|52", "2026-11-26|Starter|28",
                "2026-11-26|Dessert|18", "2026-11-26|Beverage|55");
        seed(EMPLOYEES,
                "3001|Rahim Uddin|01711111111|Kitchen|2024-01-15",
                "3002|Karim Hossain|01722222222|Security|2023-06-01",
                "3003|Nasrin Akter|01733333333|Admin|2022-09-10",
                "3004|Sultana Begum|01744444444|Kitchen|2025-02-20",
                "3005|Jamal Mia|01755555555|Security|2024-08-05");
        seed(LEAVES,
                "L01|3001|Medical leave for 2 days|Pending",
                "L02|3004|Family function|Pending",
                "L03|3002|Personal work|Approved");
        seed(SALARY,
                "2026-10|3001|30000.0|28|28000.0",
                "2026-10|3002|25000.0|30|25000.0",
                "2026-11|3003|40000.0|27|36000.0");
        seed(HYGIENE);
        seed(GROCERY);
        seed(SHIFTS);
        seed(ATTENDANCE);
    }

    private static Path path(String file) { return Paths.get(DIR, file); }

    private static void seed(String file, String... lines) {
        if (!Files.exists(path(file))) writeLines(file, Arrays.asList(lines));
    }

    public static List<String> readLines(String file) {
        List<String> out = new ArrayList<>();
        Path p = path(file);
        if (!Files.exists(p)) return out;
        try {
            for (String line : Files.readAllLines(p, StandardCharsets.UTF_8)) {
                if (!line.trim().isEmpty()) out.add(line.trim());
            }
        } catch (IOException e) {
            throw new RuntimeException("Cannot read " + file, e);
        }
        return out;
    }

    public static void writeLines(String file, List<String> lines) {
        try {
            Files.write(path(file), lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Cannot write " + file, e);
        }
    }
}
