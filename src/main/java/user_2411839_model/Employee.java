package user_2411839_model;

import java.io.Serializable;
import java.util.List;

public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int staffId;
    private String fullName;
    private String phone;
    private String department;
    private String joiningDate;

    public Employee(int staffId, String fullName, String phone, String department, String joiningDate) {
        this.staffId = staffId;
        this.fullName = fullName;
        this.phone = phone;
        this.department = department;
        this.joiningDate = joiningDate;
    }

    public int getStaffId() {
        return staffId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getDepartment() {
        return department;
    }

    public String getJoiningDate() {
        return joiningDate;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setJoiningDate(String joiningDate) {
        this.joiningDate = joiningDate;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "staffId=" + staffId +
                ", fullName=" + fullName +
                ", phone=" + phone +
                ", department=" + department +
                ", joiningDate=" + joiningDate +
                '}';
    }

    public static final List<String> DEPARTMENTS =
            List.of("Kitchen", "Security", "Admin", "Library", "Reception", "Restaurant");
}
