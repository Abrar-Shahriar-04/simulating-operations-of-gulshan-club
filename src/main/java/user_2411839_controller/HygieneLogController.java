package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import user_2411839_model.HygieneLog;
import util.BinaryFileUtil;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

import java.time.LocalDate;
import java.util.ArrayList;

/** Kitchen Manager, Goal-3: Kitchen Hygiene Log. */
public class HygieneLogController {
    @FXML
    private DatePicker datePicker;
    @FXML
    private CheckBox floorsCheckBox, countersCheckBox, utensilsCheckBox, fridgeCheckBox, binsCheckBox, staffCheckBox;
    @FXML
    private TableView<HygieneLog> logTable;
    @FXML
    private TableColumn<HygieneLog, String> logDateColumn, tasksColumn;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        logDateColumn.setCellValueFactory(new PropertyValueFactory<>("logDate"));
        tasksColumn.setCellValueFactory(new PropertyValueFactory<>("completedTasks"));
        datePicker.setValue(LocalDate.now());
        ArrayList<HygieneLog> logs = BinaryFileUtil.readList(DataFiles.HYGIENE);
        logTable.getItems().setAll(logs);
    }

    @FXML
    public void onSaveLogClick(ActionEvent actionEvent) {
        LocalDate date = datePicker.getValue();
        if (date == null) {
            StatusUtil.error(statusLabel, "Select date");
            return;
        }
        ArrayList<String> done = new ArrayList<>();
        if (floorsCheckBox.isSelected()) done.add("Floors cleaned");
        if (countersCheckBox.isSelected()) done.add("Counters sanitized");
        if (utensilsCheckBox.isSelected()) done.add("Utensils washed");
        if (fridgeCheckBox.isSelected()) done.add("Fridge cleaned");
        if (binsCheckBox.isSelected()) done.add("Bins emptied");
        if (staffCheckBox.isSelected()) done.add("Staff hygiene checked");
        if (done.isEmpty()) {
            StatusUtil.error(statusLabel, "Select at least one completed cleaning task");
            return;
        }
        ArrayList<HygieneLog> logs = BinaryFileUtil.readList(DataFiles.HYGIENE);
        logs.add(new HygieneLog(date.toString(), String.join(", ", done)));
        BinaryFileUtil.saveList(DataFiles.HYGIENE, logs);
        logTable.getItems().setAll(logs);

        floorsCheckBox.setSelected(false);
        countersCheckBox.setSelected(false);
        utensilsCheckBox.setSelected(false);
        fridgeCheckBox.setSelected(false);
        binsCheckBox.setSelected(false);
        staffCheckBox.setSelected(false);
        StatusUtil.success(statusLabel, "Log Saved Successfully");
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/kitchen-dashboard-view.fxml",
                "Kitchen Manager Dashboard");
    }
}
