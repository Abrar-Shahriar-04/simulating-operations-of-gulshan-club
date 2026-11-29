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

/** HR Manager, Goal-1: Register New Staff Profile. */
public class RegisterStaffController {
    @FXML
    private TextField fullNameField, staffIdField, phoneField;
    @FXML
    private ComboBox<String> departmentComboBox;
    @FXML
    private DatePicker joiningDatePicker;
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
        ArrayList<Employee> employees = BinaryFileUtil.readList(DataFiles.EMPLOYEES);
        employeeTable.getItems().setAll(employees);
    }

    @FXML
    public void onSaveProfileClick(ActionEvent actionEvent) {
        String name = fullNameField.getText().trim();
        String idText = staffIdField.getText().trim();
        String phone = phoneField.getText().trim();
        String department = departmentComboBox.getValue();
        if (name.isEmpty() || !idText.matches("\\d{1,9}") || !phone.matches("\\d{11}")
                || department == null || joiningDatePicker.getValue() == null) {
            StatusUtil.error(statusLabel, "Please fill all fields correctly (numeric ID, 11-digit phone)");
            return;
        }
        int staffId = Integer.parseInt(idText);
        if (DataFiles.findEmployee(staffId) != null) {
            StatusUtil.error(statusLabel, "Employee ID already exists");
            return;
        }
        ArrayList<Employee> employees = BinaryFileUtil.readList(DataFiles.EMPLOYEES);
        employees.add(new Employee(staffId, name, phone, department, joiningDatePicker.getValue().toString()));
        BinaryFileUtil.saveList(DataFiles.EMPLOYEES, employees);
        employeeTable.getItems().setAll(employees);
        fullNameField.clear();
        staffIdField.clear();
        phoneField.clear();
        departmentComboBox.setValue(null);
        joiningDatePicker.setValue(null);
        StatusUtil.success(statusLabel, "Employee Profile Registered");
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/hr-dashboard-view.fxml",
                "HR Manager Dashboard");
    }
}
