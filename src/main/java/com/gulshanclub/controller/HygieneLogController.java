package com.gulshanclub.controller;

import com.gulshanclub.model.HygieneLog;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableView;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Kitchen Manager, Goal-3: Kitchen Hygiene Log. */
public class HygieneLogController extends BaseController {
    @FXML private DatePicker datePicker;
    @FXML private CheckBox cbFloors, cbCounters, cbUtensils, cbFridge, cbBins, cbStaff;
    @FXML private TableView<HygieneLog> logTable;

    private final ObservableList<HygieneLog> logs = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        datePicker.setValue(LocalDate.now());
        logTable.setItems(logs);
        logs.setAll(HygieneLog.loadAll());
    }

    @FXML
    private void handleSave() {
        LocalDate date = datePicker.getValue();
        if (date == null) {
            showError("Select date");
            return;
        }
        List<String> done = new ArrayList<>();
        if (cbFloors.isSelected()) done.add("Floors cleaned");
        if (cbCounters.isSelected()) done.add("Counters sanitized");
        if (cbUtensils.isSelected()) done.add("Utensils washed");
        if (cbFridge.isSelected()) done.add("Fridge cleaned");
        if (cbBins.isSelected()) done.add("Bins emptied");
        if (cbStaff.isSelected()) done.add("Staff hygiene checked");
        if (done.isEmpty()) {
            showError("Select at least one completed cleaning task");
            return;
        }
        List<HygieneLog> all = HygieneLog.loadAll();
        all.add(new HygieneLog(date.toString(), String.join(", ", done)));
        HygieneLog.saveAll(all);
        logs.setAll(all);
        for (CheckBox c : new CheckBox[]{cbFloors, cbCounters, cbUtensils, cbFridge, cbBins, cbStaff}) c.setSelected(false);
        showInfo("Log Saved Successfully");
    }
}
