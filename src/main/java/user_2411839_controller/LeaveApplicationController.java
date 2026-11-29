package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import user_2411839_model.LeaveApplication;
import util.BinaryFileUtil;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

import java.util.ArrayList;

/** HR Manager, Goal-3: Process Leave Applications. */
public class LeaveApplicationController {
    @FXML
    private TableView<LeaveApplication> leaveTable;
    @FXML
    private TableColumn<LeaveApplication, String> leaveIdColumn, reasonColumn, statusColumn;
    @FXML
    private TableColumn<LeaveApplication, Integer> staffIdColumn;
    @FXML
    private Label detailsLabel, statusLabel;
    @FXML
    private ComboBox<String> decisionComboBox;

    @FXML
    public void initialize() {
        leaveIdColumn.setCellValueFactory(new PropertyValueFactory<>("leaveId"));
        staffIdColumn.setCellValueFactory(new PropertyValueFactory<>("staffId"));
        reasonColumn.setCellValueFactory(new PropertyValueFactory<>("reason"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        decisionComboBox.getItems().addAll("Approved", "Rejected");
        ArrayList<LeaveApplication> leaves = BinaryFileUtil.readList(DataFiles.LEAVES);
        leaveTable.getItems().setAll(leaves);

        leaveTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, selected) -> {
            if (selected != null) {
                detailsLabel.setText("Leave " + selected.getLeaveId() + " | Staff " + selected.getStaffId()
                        + " | Reason: " + selected.getReason() + " | Status: " + selected.getStatus());
            }
        });
    }

    @FXML
    public void onUpdateStatusClick(ActionEvent actionEvent) {
        LeaveApplication selected = leaveTable.getSelectionModel().getSelectedItem();
        String decision = decisionComboBox.getValue();
        if (selected == null || decision == null) {
            StatusUtil.error(statusLabel, "Select an Application and Status first");
            return;
        }
        ArrayList<LeaveApplication> leaves = BinaryFileUtil.readList(DataFiles.LEAVES);
        LeaveApplication target = null;
        for (LeaveApplication l : leaves) {
            if (l.getLeaveId().equals(selected.getLeaveId())) {
                target = l;
            }
        }
        if (target == null) {
            leaveTable.getItems().setAll(leaves);
            StatusUtil.error(statusLabel, "Leave Request not Found");
            return;
        }
        target.setStatus(decision);
        BinaryFileUtil.saveList(DataFiles.LEAVES, leaves);
        leaveTable.getItems().setAll(leaves);
        detailsLabel.setText("Leave " + target.getLeaveId() + " marked " + decision);
        StatusUtil.success(statusLabel, "Decision saved");
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/hr-dashboard-view.fxml",
                "HR Manager Dashboard");
    }
}
