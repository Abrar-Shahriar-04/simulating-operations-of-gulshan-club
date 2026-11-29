package com.gulshanclub.controller;

import com.gulshanclub.model.Employee;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.util.List;

/** HR Manager, Goal-1: Register New Staff Profile. */
public class RegisterStaffController extends BaseController {
    @FXML private TextField nameField, idField, phoneField;
    @FXML private ComboBox<String> deptBox;
    @FXML private DatePicker joinDatePicker;

    @FXML
    public void initialize() {
        deptBox.getItems().setAll(Employee.DEPARTMENTS);
    }

    @FXML
    private void handleSave() {
        String name = nameField.getText().trim();
        String id = idField.getText().trim();
        String phone = phoneField.getText().trim();
        String dept = deptBox.getValue();
        if (name.isEmpty() || !id.matches("\\d+") || !phone.matches("\\d{11}")
                || dept == null || joinDatePicker.getValue() == null) {
            showError("Please fill all fields correctly (numeric ID, 11-digit phone)");
            return;
        }
        if (Employee.findById(id) != null) {
            showError("Employee ID already exists");
            return;
        }
        List<Employee> all = Employee.loadAll();
        all.add(new Employee(id, name, phone, dept, joinDatePicker.getValue().toString()));
        Employee.saveAll(all);
        nameField.clear();
        idField.clear();
        phoneField.clear();
        deptBox.getSelectionModel().clearSelection();
        joinDatePicker.setValue(null);
        showInfo("Employee Profile Registered");
    }
}
