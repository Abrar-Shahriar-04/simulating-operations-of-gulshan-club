package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import user_2411839.User;
import util.SceneSwitcher;

public class HRDashboardController {

    @FXML
    private Label userLabel;

    @FXML
    public void initialize() {
        User user = User.getCurrentUser();
        if (user != null) {
            userLabel.setText(user.getName() + " (ID " + user.getId() + ")");
        }
    }

    @FXML
    public void onRegisterStaffClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/register-staff-view.fxml",
                "Register New Staff Profile");
    }

    @FXML
    public void onAttendanceClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/attendance-view.fxml",
                "Log Daily Staff Attendance");
    }

    @FXML
    public void onLeaveClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/leave-application-view.fxml",
                "Process Leave Applications");
    }

    @FXML
    public void onEmployeeSearchClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/employee-search-view.fxml",
                "Search Employee Profile");
    }

    @FXML
    public void onDepartmentListClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/department-list-view.fxml",
                "Department Employee List");
    }

    @FXML
    public void onSalaryClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/salary-calculation-view.fxml",
                "Calculate Monthly Salary");
    }

    @FXML
    public void onPayrollExportClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/payroll-export-view.fxml",
                "Save Payroll Summary");
    }

    @FXML
    public void onClearFormClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/clear-form-view.fxml",
                "Clear HR Form Inputs");
    }

    @FXML
    public void onLogOutClick(ActionEvent actionEvent) {
        User user = User.getCurrentUser();
        if (user != null) {
            user.logOut();
        }
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/login-view.fxml",
                "Login");
    }
}
