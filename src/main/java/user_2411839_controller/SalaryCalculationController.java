package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import user_2411839_model.SalaryRecord;
import util.BinaryFileUtil;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

import java.time.YearMonth;
import java.util.ArrayList;

/** HR Manager, Goal-6: Calculate Monthly Salary (the result is also saved for the payroll export). */
public class SalaryCalculationController {
    @FXML
    private TextField staffIdField, basicSalaryField, presentDaysField;
    @FXML
    private Label netSalaryLabel, statusLabel;

    @FXML
    public void onCalculateClick(ActionEvent actionEvent) {
        int staffId;
        double basicSalary;
        int presentDays;
        try {
            staffId = Integer.parseInt(staffIdField.getText().trim());
            basicSalary = Double.parseDouble(basicSalaryField.getText().trim());
            presentDays = Integer.parseInt(presentDaysField.getText().trim());
            if (basicSalary <= 0 || presentDays < 0 || presentDays > 31) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            StatusUtil.error(statusLabel, "Enter valid positive numeric values (Present Days must be 0 to 31)");
            return;
        }
        if (DataFiles.findEmployee(staffId) == null) {
            StatusUtil.error(statusLabel, "Employee ID does not exist");
            return;
        }
        double netSalary = Math.round((basicSalary / 30.0) * presentDays * 100.0) / 100.0;
        netSalaryLabel.setText(String.format("Net Salary: Tk %.2f", netSalary));

        String month = YearMonth.now().toString();
        ArrayList<SalaryRecord> records = BinaryFileUtil.readList(DataFiles.SALARY);
        records.removeIf(r -> r.getMonth().equals(month) && r.getStaffId() == staffId);
        records.add(new SalaryRecord(month, staffId, basicSalary, presentDays, netSalary));
        BinaryFileUtil.saveList(DataFiles.SALARY, records);
        StatusUtil.success(statusLabel, "Salary calculated and saved for " + month);
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/hr-dashboard-view.fxml",
                "HR Manager Dashboard");
    }
}
