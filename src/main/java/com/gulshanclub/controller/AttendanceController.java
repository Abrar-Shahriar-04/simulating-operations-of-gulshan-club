package com.gulshanclub.controller;

import com.gulshanclub.model.Attendance;
import com.gulshanclub.model.Employee;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.util.List;

/** HR Manager, Goal-2: Log Daily Staff Attendance. */
public class AttendanceController extends BaseController {
    @FXML private DatePicker datePicker;
    @FXML private TextField staffIdField;
    @FXML private CheckBox presentCheck;

    @FXML
    public void initialize() {
        datePicker.setValue(LocalDate.now());
    }

    @FXML
    private void handleSubmit() {
        LocalDate date = datePicker.getValue();
        String id = staffIdField.getText().trim();
        if (date == null || !id.matches("\\d+")) {
            showError("Pick a date and enter a valid numeric staff ID");
            return;
        }
        if (Employee.findById(id) == null) {
            showError("Employee Id not found");
            return;
        }
        List<Attendance> all = Attendance.loadAll();
        all.removeIf(a -> a.getStaffId().equals(id) && a.getDate().equals(date.toString()));
        all.add(new Attendance(date.toString(), id, presentCheck.isSelected()));
        Attendance.saveAll(all);
        staffIdField.clear();
        presentCheck.setSelected(false);
        showInfo("Attendance logged successfully");
    }
}
