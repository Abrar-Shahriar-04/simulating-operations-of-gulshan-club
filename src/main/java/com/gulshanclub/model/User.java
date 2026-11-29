package com.gulshanclub.model;

import com.gulshanclub.util.FileManager;

import java.util.*;
import java.util.stream.Collectors;

public class User {
    private String id;
    private String name;
    private String password;
    private String role;

    public User(String id, String name, String password, String role) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.role = role;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    /** One line of the text file: fields separated by "|". */
    public String toLine() {
        return String.join("|", String.valueOf(id), String.valueOf(name), String.valueOf(password), String.valueOf(role));
    }

    public static User fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 4) return null;
        try {
            return new User(p[0], p[1], p[2], p[3]);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static List<User> loadAll() {
        List<User> list = new ArrayList<>();
        for (String line : FileManager.readLines(FileManager.USERS)) {
            User item = fromLine(line);
            if (item != null) list.add(item);
        }
        return list;
    }

    public static void saveAll(List<User> list) {
        FileManager.writeLines(FileManager.USERS, list.stream().map(User::toLine).collect(Collectors.toList()));
    }
}
