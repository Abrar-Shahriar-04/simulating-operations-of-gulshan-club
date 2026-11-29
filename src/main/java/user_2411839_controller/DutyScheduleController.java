package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import user_2411839_model.DutyShift;
import util.BinaryFileUtil;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

import java.time.LocalDate;
import java.util.ArrayList;

/** Kitchen Manager, Goal-5: Staff Duty Schedule. */
public class DutyScheduleController {
    @FXML
    private TextField staffIdField;
    @FXML
    private DatePicker workDatePicker;
    @FXML
    private ComboBox<String> shiftComboBox;
    @FXML
    private TableView<DutyShift> rosterTable;
    @FXML
    private TableColumn<DutyShift, Integer> staffIdColumn;
    @FXML
    private TableColumn<DutyShift, String> workDateColumn, shiftColumn;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        staffIdColumn.setCellValueFactory(new PropertyValueFactory<>("staffId"));
        workDateColumn.setCellValueFactory(new PropertyValueFactory<>("workDate"));
        shiftColumn.setCellValueFactory(new PropertyValueFactory<>("shift"));
        shiftComboBox.getItems().addAll("Morning", "Evening", "Night");
        ArrayList<DutyShift> roster = BinaryFileUtil.readList(DataFiles.DUTY);
        rosterTable.getItems().setAll(roster);
    }

    @FXML
    public void onAssignShiftClick(ActionEvent actionEvent) {
        String idText = staffIdField.getText().trim();
        LocalDate date = workDatePicker.getValue();
        String shift = shiftComboBox.getValue();
        if (!idText.matches("\\d{1,9}") || date == null || shift == null) {
            StatusUtil.error(statusLabel, "Enter a numeric staff ID, select work date and shift");
            return;
        }
        int staffId = Integer.parseInt(idText);
        if (DataFiles.findEmployee(staffId) == null) {
            StatusUtil.error(statusLabel, "Staff Id is not found");
            return;
        }
        ArrayList<DutyShift> roster = BinaryFileUtil.readList(DataFiles.DUTY);
        roster.removeIf(d -> d.getStaffId() == staffId && d.getWorkDate().equals(date.toString()));
        roster.add(new DutyShift(staffId, date.toString(), shift));
        BinaryFileUtil.saveList(DataFiles.DUTY, roster);
        rosterTable.getItems().setAll(roster);
        staffIdField.clear();
        StatusUtil.success(statusLabel, "Shift assigned and table updated");
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/kitchen-dashboard-view.fxml",
                "Kitchen Manager Dashboard");
    }
}
