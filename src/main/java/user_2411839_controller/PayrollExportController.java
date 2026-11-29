package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import user_2411839_model.Employee;
import user_2411839_model.SalaryRecord;
import util.BinaryFileUtil;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;

/** HR Manager, Goal-7: Save Payroll Summary to Text File. */
public class PayrollExportController {
    @FXML
    private ComboBox<String> monthComboBox;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        Set<String> months = new TreeSet<>(Collections.reverseOrder());
        YearMonth now = YearMonth.now();
        for (int i = 0; i < 12; i++) {
            months.add(now.minusMonths(i).toString());
        }
        ArrayList<SalaryRecord> records = BinaryFileUtil.readList(DataFiles.SALARY);
        for (SalaryRecord r : records) {
            months.add(r.getMonth());
        }
        monthComboBox.getItems().addAll(months);
    }

    @FXML
    public void onExportClick(ActionEvent actionEvent) {
        String month = monthComboBox.getValue();
        if (month == null) {
            StatusUtil.error(statusLabel, "Please select a month to export");
            return;
        }
        ArrayList<SalaryRecord> records = BinaryFileUtil.readList(DataFiles.SALARY);
        ArrayList<String> lines = new ArrayList<>();
        lines.add("PAYROLL SUMMARY - " + month);
        lines.add(String.format("%-8s %-20s %12s %8s %14s", "StaffID", "Name", "Basic", "Present", "Net Salary"));
        double total = 0;
        int count = 0;
        for (SalaryRecord r : records) {
            if (!r.getMonth().equals(month)) {
                continue;
            }
            Employee e = DataFiles.findEmployee(r.getStaffId());
            String name = e == null ? "(unknown)" : e.getFullName();
            lines.add(String.format("%-8d %-20s %12.2f %8d %14.2f",
                    r.getStaffId(), name, r.getBasicSalary(), r.getPresentDays(), r.getNetSalary()));
            total += r.getNetSalary();
            count++;
        }
        if (count == 0) {
            StatusUtil.error(statusLabel, "No Payroll data found for this month");
            return;
        }
        lines.add(String.format("TOTAL NET PAYOUT: Tk %.2f", total));
        try {
            Files.write(Paths.get(DataFiles.PAYROLL_SUMMARY), lines);
            StatusUtil.success(statusLabel, "File exported successfully (" + DataFiles.PAYROLL_SUMMARY + ")");
        } catch (IOException e) {
            StatusUtil.error(statusLabel, "Could not write the payroll file");
        }
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/hr-dashboard-view.fxml",
                "HR Manager Dashboard");
    }
}
