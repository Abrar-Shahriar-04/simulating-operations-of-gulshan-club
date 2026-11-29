package user_2411839_model;

import java.io.Serializable;
import java.util.List;

public class AttendanceRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String attendanceDate;
    private int staffId;
    private boolean present;

    public AttendanceRecord(String attendanceDate, int staffId, boolean present) {
        this.attendanceDate = attendanceDate;
        this.staffId = staffId;
        this.present = present;
    }

    public String getAttendanceDate() {
        return attendanceDate;
    }

    public int getStaffId() {
        return staffId;
    }

    public boolean isPresent() {
        return present;
    }

    public void setAttendanceDate(String attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }

    @Override
    public String toString() {
        return "AttendanceRecord{" +
                "attendanceDate=" + attendanceDate +
                ", staffId=" + staffId +
                ", present=" + present +
                '}';
    }
}
