package com.gulshanclub.controller;

import com.gulshanclub.model.Employee;
import com.gulshanclub.model.SalaryRecord;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.time.YearMonth;
import java.util.List;

/** HR Manager, Goal-6: Calculate Monthly Salary (result is also stored for the payroll export). */
public class SalaryController extends BaseController {
    @FXML private TextField idField, basicField, daysField;
    @FXML private Label resultLabel;

    @FXML
    private void handleCalculate() {
        String id = idField.getText().trim();
        double basic;
        int days;
        try {
            if (id.isEmpty()) throw new NumberFormatException();
            basic = Double.parseDouble(basicField.getText().trim());
            days = Integer.parseInt(daysField.getText().trim());
            if (basic <= 0 || days < 0 || days > 31) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            showError("Enter valid positive numeric values (Present Days must be 0 to 31)");
            return;
        }
        if (Employee.findById(id) == null) {
            showError("Employee ID does not exist");
            return;
        }
        double net = Math.round((basic / 30.0) * days * 100.0) / 100.0;
        resultLabel.setText(String.format("Net Salary: Tk %.2f", net));

        String month = YearMonth.now().toString();
        List<SalaryRecord> all = SalaryRecord.loadAll();
        all.removeIf(r -> r.getMonth().equals(month) && r.getStaffId().equals(id));
        all.add(new SalaryRecord(month, id, basic, days, net));
        SalaryRecord.saveAll(all);
    }
}
