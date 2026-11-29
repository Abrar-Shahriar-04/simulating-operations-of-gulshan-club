package com.example.gulshanclubmanagement.Abrar_2530766.Club_Receptionist.Controller;

import com.example.gulshanclubmanagement.Abrar_2530766.Club_Receptionist.Non_User.DepartmentContact;
import com.example.gulshanclubmanagement.Abrar_2530766.Club_Receptionist.Non_User.DummyDataGenerator;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class PhoneDirectoryController {

    @FXML
    private TextField departmentField;

    @FXML
    private TextField extensionField;

    @FXML
    private TextField phoneField;

    @FXML
    private TableView<DepartmentContact> directoryTable;

    @FXML
    private TableColumn<DepartmentContact, String> colDepartment;

    @FXML
    private TableColumn<DepartmentContact, String> colExtension;

    @FXML
    private TableColumn<DepartmentContact, String> colPhone;

    private final ObservableList<DepartmentContact> contactList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colDepartment.setCellValueFactory(new PropertyValueFactory<>("departmentName"));
        colExtension.setCellValueFactory(new PropertyValueFactory<>("extensionNumber"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("emergencyHotline"));

        contactList.addAll(DummyDataGenerator.getPhoneDirectoryList());
        directoryTable.setItems(contactList);
    }

    public void handleRowSelect(MouseEvent event) {
        DepartmentContact selected = directoryTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            departmentField.setText(selected.getDepartmentName());
            extensionField.setText(selected.getExtensionNumber());
            phoneField.setText(selected.getEmergencyHotline());
        }
    }

    public void addContact(ActionEvent event) {
        String dept = departmentField.getText();
        String ext = extensionField.getText();
        String phone = phoneField.getText();

        if (dept.isEmpty() || ext.isEmpty()) {
            return;
        }

        DepartmentContact contact = new DepartmentContact(dept, ext, phone);
        contactList.add(contact);
        syncToDummyClass();
        clearFields();
    }

    public void updateContact(ActionEvent event) {
        DepartmentContact selected = directoryTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }

        String dept = departmentField.getText();
        String ext = extensionField.getText();
        String phone = phoneField.getText();

        if (!dept.isEmpty()) {
            selected.setDepartmentName(dept);
        }
        if (!ext.isEmpty()) {
            selected.setExtensionNumber(ext);
        }
        if (!phone.isEmpty()) {
            selected.setEmergencyHotline(phone);
        }

        directoryTable.refresh();
        syncToDummyClass();
        clearFields();
    }

    public void deleteContact(ActionEvent event) {
        DepartmentContact selected = directoryTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            contactList.remove(selected);
            syncToDummyClass();
            clearFields();
        }
    }

    private void syncToDummyClass() {
        ArrayList<DepartmentContact> stored = DummyDataGenerator.getPhoneDirectoryList();
        stored.clear();
        stored.addAll(contactList);
    }

    private void clearFields() {
        departmentField.clear();
        extensionField.clear();
        phoneField.clear();
    }

    public void backToDashboard(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/gulshanclubmanagement/Abrar_2530766/Club_Receptionist/receptionist_dashboard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}