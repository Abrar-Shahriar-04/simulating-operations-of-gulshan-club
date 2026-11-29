package user_2411839_model;

import java.io.Serializable;
import java.util.List;

public class DutyShift implements Serializable {
    private static final long serialVersionUID = 1L;

    private int staffId;
    private String workDate;
    private String shift;

    public DutyShift(int staffId, String workDate, String shift) {
        this.staffId = staffId;
        this.workDate = workDate;
        this.shift = shift;
    }

    public int getStaffId() {
        return staffId;
    }

    public String getWorkDate() {
        return workDate;
    }

    public String getShift() {
        return shift;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public void setWorkDate(String workDate) {
        this.workDate = workDate;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    @Override
    public String toString() {
        return "DutyShift{" +
                "staffId=" + staffId +
                ", workDate=" + workDate +
                ", shift=" + shift +
                '}';
    }
}
