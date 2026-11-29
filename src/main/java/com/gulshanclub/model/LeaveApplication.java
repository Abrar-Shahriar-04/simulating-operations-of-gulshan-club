package com.gulshanclub.model;

import com.gulshanclub.util.FileManager;

import java.util.*;
import java.util.stream.Collectors;

public class LeaveApplication {
    private String leaveId;
    private String staffId;
    private String reason;
    private String status;

    public LeaveApplication(String leaveId, String staffId, String reason, String status) {
        this.leaveId = leaveId;
        this.staffId = staffId;
        this.reason = reason;
        this.status = status;
    }

    public String getLeaveId() { return leaveId; }
    public void setLeaveId(String leaveId) { this.leaveId = leaveId; }
    public String getStaffId() { return staffId; }
    public void setStaffId(String staffId) { this.staffId = staffId; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    /** One line of the text file: fields separated by "|". */
    public String toLine() {
        return String.join("|", String.valueOf(leaveId), String.valueOf(staffId), String.valueOf(reason), String.valueOf(status));
    }

    public static LeaveApplication fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 4) return null;
        try {
            return new LeaveApplication(p[0], p[1], p[2], p[3]);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static List<LeaveApplication> loadAll() {
        List<LeaveApplication> list = new ArrayList<>();
        for (String line : FileManager.readLines(FileManager.LEAVES)) {
            LeaveApplication item = fromLine(line);
            if (item != null) list.add(item);
        }
        return list;
    }

    public static void saveAll(List<LeaveApplication> list) {
        FileManager.writeLines(FileManager.LEAVES, list.stream().map(LeaveApplication::toLine).collect(Collectors.toList()));
    }
}
