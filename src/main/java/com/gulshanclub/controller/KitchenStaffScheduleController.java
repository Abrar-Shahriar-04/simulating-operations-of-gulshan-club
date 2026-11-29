package com.gulshanclub.controller;

import com.gulshanclub.model.Employee;
import com.gulshanclub.model.ShiftAssignment;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.util.List;

/** Kitchen Manager, Goal-5: Staff Duty Schedule. */
public class KitchenStaffScheduleController extends BaseController {
    @FXML private TextField staffIdField;
    @FXML private DatePicker workDatePicker;
    @FXML private ComboBox<String> shiftBox;
    @FXML private TableView<ShiftAssignment> rosterTable;

    private final ObservableList<ShiftAssignment> roster = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        shiftBox.getItems().setAll("Morning", "Evening", "Night");
        rosterTable.setItems(roster);
        roster.setAll(ShiftAssignment.loadAll());
    }

    @FXML
    private void handleAssign() {
        String id = staffIdField.getText().trim();
        LocalDate date = workDatePicker.getValue();
        String shift = shiftBox.getValue();
        if (id.isEmpty() || date == null || shift == null) {
            showError("Please enter staff ID, work date and shift");
            return;
        }
        if (Employee.findById(id) == null) {
            showError("Staff Id is not found");
            return;
        }
        List<ShiftAssignment> all = ShiftAssignment.loadAll();
        all.removeIf(s -> s.getStaffId().equals(id) && s.getWorkDate().equals(date.toString()));
        all.add(new ShiftAssignment(id, date.toString(), shift));
        ShiftAssignment.saveAll(all);
        roster.setAll(all);
        staffIdField.clear();
        showInfo("Shift assigned and table updated");
    }
}
