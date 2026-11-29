package com.gulshanclub.controller;

import com.gulshanclub.model.LeaveApplication;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

import java.util.List;

/** HR Manager, Goal-3: Process Leave Applications. */
public class LeaveController extends BaseController {
    @FXML private TableView<LeaveApplication> leaveTable;
    @FXML private Label detailsLabel;
    @FXML private ComboBox<String> statusBox;

    private final ObservableList<LeaveApplication> leaves = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        statusBox.getItems().setAll("Approved", "Rejected");
        leaveTable.setItems(leaves);
        leaves.setAll(LeaveApplication.loadAll());
        leaveTable.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                detailsLabel.setText("Leave " + sel.getLeaveId() + " | Staff " + sel.getStaffId()
                        + " | Reason: " + sel.getReason() + " | Status: " + sel.getStatus());
            }
        });
    }

    @FXML
    private void handleUpdate() {
        LeaveApplication selected = leaveTable.getSelectionModel().getSelectedItem();
        String status = statusBox.getValue();
        if (selected == null || status == null) {
            showError("Select an Application and Status first");
            return;
        }
        List<LeaveApplication> all = LeaveApplication.loadAll();
        LeaveApplication target = null;
        for (LeaveApplication l : all) {
            if (l.getLeaveId().equals(selected.getLeaveId())) target = l;
        }
        if (target == null) {
            showError("Leave Request not Found");
            leaves.setAll(all);
            return;
        }
        target.setStatus(status);
        LeaveApplication.saveAll(all);
        leaves.setAll(all);
        detailsLabel.setText("Leave " + target.getLeaveId() + " marked " + status);
    }
}
