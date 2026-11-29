package com.gulshanclub.controller;

import com.gulshanclub.model.Employee;
import com.gulshanclub.model.SalaryRecord;
import com.gulshanclub.util.FileManager;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

/** HR Manager, Goal-7: Save Payroll Summary to Text File. */
public class PayrollExportController extends BaseController {
    @FXML private ComboBox<String> monthBox;

    @FXML
    public void initialize() {
        Set<String> months = new TreeSet<>(Collections.reverseOrder());
        YearMonth now = YearMonth.now();
        for (int i = 0; i < 12; i++) months.add(now.minusMonths(i).toString());
        for (SalaryRecord r : SalaryRecord.loadAll()) months.add(r.getMonth());
        monthBox.getItems().setAll(months);
    }

    @FXML
    private void handleExport() {
        String month = monthBox.getValue();
        if (month == null) {
            showError("Please select a month to export");
            return;
        }
        List<SalaryRecord> records = SalaryRecord.loadAll().stream()
                .filter(r -> r.getMonth().equals(month))
                .collect(Collectors.toList());
        if (records.isEmpty()) {
            showError("No Payroll data found for this month");
            return;
        }
        List<String> lines = new ArrayList<>();
        lines.add("PAYROLL SUMMARY - " + month);
        lines.add(String.format("%-8s %-20s %12s %8s %14s", "StaffID", "Name", "Basic", "Present", "Net Salary"));
        double total = 0;
        for (SalaryRecord r : records) {
            Employee e = Employee.findById(r.getStaffId());
            String name = e == null ? "(unknown)" : e.getFullName();
            lines.add(String.format("%-8s %-20s %12.2f %8d %14.2f",
                    r.getStaffId(), name, r.getBasicSalary(), r.getPresentDays(), r.getNetSalary()));
            total += r.getNetSalary();
        }
        lines.add(String.format("TOTAL NET PAYOUT: Tk %.2f", total));
        FileManager.writeLines(FileManager.PAYROLL_EXPORT, lines);
        showInfo("File exported successfully (data/" + FileManager.PAYROLL_EXPORT + ")");
    }
}
