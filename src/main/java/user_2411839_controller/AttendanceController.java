package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import user_2411839_model.AttendanceRecord;
import util.BinaryFileUtil;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

import java.time.LocalDate;
import java.util.ArrayList;

/** HR Manager, Goal-2: Log Daily Staff Attendance. */
public class AttendanceController {
    @FXML
    private DatePicker attendanceDatePicker;
    @FXML
    private TextField staffIdField;
    @FXML
    private CheckBox presentCheckBox;
    @FXML
    private TableView<AttendanceRecord> attendanceTable;
    @FXML
    private TableColumn<AttendanceRecord, String> attendanceDateColumn;
    @FXML
    private TableColumn<AttendanceRecord, Integer> staffIdColumn;
    @FXML
    private TableColumn<AttendanceRecord, Boolean> presentColumn;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        attendanceDateColumn.setCellValueFactory(new PropertyValueFactory<>("attendanceDate"));
        staffIdColumn.setCellValueFactory(new PropertyValueFactory<>("staffId"));
        presentColumn.setCellValueFactory(new PropertyValueFactory<>("present"));
        attendanceDatePicker.setValue(LocalDate.now());
        ArrayList<AttendanceRecord> records = BinaryFileUtil.readList(DataFiles.ATTENDANCE);
        attendanceTable.getItems().setAll(records);
    }

    @FXML
    public void onSubmitAttendanceClick(ActionEvent actionEvent) {
        LocalDate date = attendanceDatePicker.getValue();
        String idText = staffIdField.getText().trim();
        if (date == null || !idText.matches("\\d{1,9}")) {
            StatusUtil.error(statusLabel, "Pick a date and enter a valid numeric staff ID");
            return;
        }
        int staffId = Integer.parseInt(idText);
        if (DataFiles.findEmployee(staffId) == null) {
            StatusUtil.error(statusLabel, "Employee Id not found");
            return;
        }
        ArrayList<AttendanceRecord> records = BinaryFileUtil.readList(DataFiles.ATTENDANCE);
        records.removeIf(a -> a.getStaffId() == staffId && a.getAttendanceDate().equals(date.toString()));
        records.add(new AttendanceRecord(date.toString(), staffId, presentCheckBox.isSelected()));
        BinaryFileUtil.saveList(DataFiles.ATTENDANCE, records);
        attendanceTable.getItems().setAll(records);
        staffIdField.clear();
        presentCheckBox.setSelected(false);
        StatusUtil.success(statusLabel, "Attendance logged successfully");
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/hr-dashboard-view.fxml",
                "HR Manager Dashboard");
    }
}
