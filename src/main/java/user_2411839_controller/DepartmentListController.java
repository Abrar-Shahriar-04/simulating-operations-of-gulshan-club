package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import user_2411839_model.Employee;
import util.BinaryFileUtil;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

import java.util.ArrayList;

/** HR Manager, Goal-5: View Department Employee List. */
public class DepartmentListController {
    @FXML
    private ComboBox<String> departmentComboBox;
    @FXML
    private TableView<Employee> employeeTable;
    @FXML
    private TableColumn<Employee, Integer> staffIdColumn;
    @FXML
    private TableColumn<Employee, String> fullNameColumn, phoneColumn, departmentColumn, joiningDateColumn;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        staffIdColumn.setCellValueFactory(new PropertyValueFactory<>("staffId"));
        fullNameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        departmentColumn.setCellValueFactory(new PropertyValueFactory<>("department"));
        joiningDateColumn.setCellValueFactory(new PropertyValueFactory<>("joiningDate"));
        departmentComboBox.getItems().addAll(Employee.DEPARTMENTS);
    }

    @FXML
    public void onFilterClick(ActionEvent actionEvent) {
        String department = departmentComboBox.getValue();
        if (department == null) {
            StatusUtil.error(statusLabel, "Please select a department");
            return;
        }
        ArrayList<Employee> employees = BinaryFileUtil.readList(DataFiles.EMPLOYEES);
        ArrayList<Employee> matches = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getDepartment().equals(department)) {
                matches.add(e);
            }
        }
        employeeTable.getItems().setAll(matches);
        if (matches.isEmpty()) {
            StatusUtil.error(statusLabel, "No records found for this department");
            return;
        }
        StatusUtil.success(statusLabel, matches.size() + " employee(s) in " + department);
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/hr-dashboard-view.fxml",
                "HR Manager Dashboard");
    }
}
