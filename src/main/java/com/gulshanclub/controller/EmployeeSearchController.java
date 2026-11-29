package com.gulshanclub.controller;

import com.gulshanclub.model.Employee;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/** HR Manager, Goal-4: Search Employee Profile by ID. */
public class EmployeeSearchController extends BaseController {
    @FXML private TextField idField;
    @FXML private Label nameLabel, phoneLabel, deptLabel;

    @FXML
    private void handleSearch() {
        String id = idField.getText().trim();
        if (!id.matches("\\d+")) {
            showError("Staff ID must be numeric");
            return;
        }
        Employee e = Employee.findById(id);
        if (e == null) {
            nameLabel.setText("-");
            phoneLabel.setText("-");
            deptLabel.setText("-");
            showError("Employee not found");
            return;
        }
        nameLabel.setText(e.getFullName());
        phoneLabel.setText(e.getPhone());
        deptLabel.setText(e.getDepartment());
    }
}
