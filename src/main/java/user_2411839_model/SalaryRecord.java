package user_2411839_model;

import java.io.Serializable;
import java.util.List;

public class SalaryRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String month;
    private int staffId;
    private double basicSalary;
    private int presentDays;
    private double netSalary;

    public SalaryRecord(String month, int staffId, double basicSalary, int presentDays, double netSalary) {
        this.month = month;
        this.staffId = staffId;
        this.basicSalary = basicSalary;
        this.presentDays = presentDays;
        this.netSalary = netSalary;
    }

    public String getMonth() {
        return month;
    }

    public int getStaffId() {
        return staffId;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public int getPresentDays() {
        return presentDays;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public void setPresentDays(int presentDays) {
        this.presentDays = presentDays;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    @Override
    public String toString() {
        return "SalaryRecord{" +
                "month=" + month +
                ", staffId=" + staffId +
                ", basicSalary=" + basicSalary +
                ", presentDays=" + presentDays +
                ", netSalary=" + netSalary +
                '}';
    }
}
