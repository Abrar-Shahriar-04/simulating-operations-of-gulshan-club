package com.gulshanclub.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import com.gulshanclub.model.Employee;

/** HR Manager, Goal-8: Clear HR Form Inputs. */
public class ClearHrFormController extends BaseController {
    @FXML private TextField nameField, idField, phoneField;
    @FXML private ComboBox<String> deptBox;
    @FXML private DatePicker datePicker;
    @FXML private TextArea notesArea;

    @FXML
    public void initialize() {
        deptBox.getItems().setAll(Employee.DEPARTMENTS);
    }

    @FXML
    private void handleClear() {
        boolean empty = isBlank(nameField.getText()) && isBlank(idField.getText()) && isBlank(phoneField.getText())
                && deptBox.getValue() == null && datePicker.getValue() == null && isBlank(notesArea.getText());
        if (empty) {
            showInfo("The form is already empty");
            return;
        }
        nameField.clear();
        idField.clear();
        phoneField.clear();
        notesArea.clear();
        deptBox.getSelectionModel().clearSelection();
        datePicker.setValue(null);
    }
}
