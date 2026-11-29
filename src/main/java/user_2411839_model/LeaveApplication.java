package user_2411839_model;

import java.io.Serializable;
import java.util.List;

public class LeaveApplication implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String leaveId;
    private int staffId;
    private String reason;
    private String status;

    public LeaveApplication(String leaveId, int staffId, String reason, String status) {
        this.leaveId = leaveId;
        this.staffId = staffId;
        this.reason = reason;
        this.status = status;
    }

    public String getLeaveId() {
        return leaveId;
    }

    public int getStaffId() {
        return staffId;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "LeaveApplication{" +
                "leaveId=" + leaveId +
                ", staffId=" + staffId +
                ", reason=" + reason +
                ", status=" + status +
                '}';
    }
}
