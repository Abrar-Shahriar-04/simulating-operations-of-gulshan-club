package com.gulshanclub.controller;

import com.gulshanclub.model.Employee;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;

import java.util.List;
import java.util.stream.Collectors;

/** HR Manager, Goal-5: View Department Employee List. */
public class DepartmentListController extends BaseController {
    @FXML private ComboBox<String> deptBox;
    @FXML private TableView<Employee> employeeTable;

    private final ObservableList<Employee> shown = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        deptBox.getItems().setAll(Employee.DEPARTMENTS);
        employeeTable.setItems(shown);
    }

    @FXML
    private void handleFilter() {
        String dept = deptBox.getValue();
        if (dept == null) {
            showError("Please select a department");
            return;
        }
        List<Employee> result = Employee.loadAll().stream()
                .filter(e -> e.getDepartment().equals(dept))
                .collect(Collectors.toList());
        if (result.isEmpty()) {
            shown.clear();
            showError("No records found for this department");
            return;
        }
        shown.setAll(result);
    }
}
