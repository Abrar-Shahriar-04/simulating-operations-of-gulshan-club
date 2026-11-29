package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import user_2411839_model.Employee;
import util.SceneSwitcher;
import util.StatusUtil;

/** HR Manager, Goal-8: Clear HR Form Inputs. */
public class ClearFormController {
    @FXML
    private TextField fullNameField, staffIdField, phoneField;
    @FXML
    private ComboBox<String> departmentComboBox;
    @FXML
    private DatePicker datePicker;
    @FXML
    private TextArea notesArea;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        departmentComboBox.getItems().addAll(Employee.DEPARTMENTS);
    }

    @FXML
    public void onClearFormClick(ActionEvent actionEvent) {
        boolean empty = fullNameField.getText().trim().isEmpty()
                && staffIdField.getText().trim().isEmpty()
                && phoneField.getText().trim().isEmpty()
                && departmentComboBox.getValue() == null
                && datePicker.getValue() == null
                && notesArea.getText().trim().isEmpty();
        if (empty) {
            StatusUtil.error(statusLabel, "The form is already empty");
            return;
        }
        fullNameField.clear();
        staffIdField.clear();
        phoneField.clear();
        notesArea.clear();
        departmentComboBox.setValue(null);
        datePicker.setValue(null);
        StatusUtil.success(statusLabel, "Form cleared");
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/HRManager/hr-dashboard-view.fxml",
                "HR Manager Dashboard");
    }
}
