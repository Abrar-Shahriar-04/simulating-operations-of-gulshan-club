package user_2411839;

import java.time.LocalDate;

public class KitchenManager extends User {
    private static final long serialVersionUID = 1L;

    private String designation, department;
    private LocalDate dateOfJoining;

    public KitchenManager(int id, String name, String gender, String userName, String pw, String address, String email, String phoneNum, LocalDate dob, String designation, String department, LocalDate dateOfJoining) {
        super(id, name, gender, userName, pw, address, email, phoneNum, dob);
        this.designation = designation;
        this.department = department;
        this.dateOfJoining = dateOfJoining;
    }

    public String getDesignation() {
        return designation;
    }

    public String getDepartment() {
        return department;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    @Override
    public String toString() {
        return "KitchenManager{" +
                "designation='" + designation + '\'' +
                ", department='" + department + '\'' +
                ", dateOfJoining=" + dateOfJoining +
                ", id=" + id +
                '}';
    }

    /** Saves the changed profile details (phone, email, address, ...) to the users file. */
    @Override
    public void updateProfile() {
        saveToFile();
    }
}
