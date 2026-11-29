package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import user_2411839_model.Employee;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

/** HR Manager, Goal-4: Search Employee Profile by ID. */
public class EmployeeSearchController {
    @FXML
    private TextField staffIdField;
    @FXML
    private Label nameLabel, phoneLabel, departmentLabel, joiningDateLabel, statusLabel;

    @FXML
    public void onSearchClick(ActionEvent actionEvent) {
        String idText = staffIdField.getText().trim();
        if (!idText.matches("\\d{1,9}")) {
            StatusUtil.error(statusLabel, "Staff ID must be numeric");
            return;
        }
        Employee employee = DataFiles.findEmployee(Integer.parseInt(idText));
        if (employee == null) {
            nameLabel.setText("-");
            phoneLabel.setText("-");
            departmentLabel.setText("-");
            joiningDateLabel.setText("-");
            StatusUtil.error(statusLabel, "Employee not found");
            return;
        }
        nameLabel.setText(employee.getFullName());
        phoneLabel.setText(employee.getPhone());
        departmentLabel.setText(employee.getDepartment());
        joiningDateLabel.setText(employee.getJoiningDate());
        StatusUtil.success(statusLabel, "Employee found");
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/hr-dashboard-view.fxml",
                "HR Manager Dashboard");
    }
}
