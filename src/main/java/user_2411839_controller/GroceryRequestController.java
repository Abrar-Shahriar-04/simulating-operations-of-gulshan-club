package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import user_2411839_model.GroceryRequest;
import util.BinaryFileUtil;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

import java.time.LocalDate;
import java.util.ArrayList;

/** Kitchen Manager, Goal-4: Grocery Request. */
public class GroceryRequestController {
    @FXML
    private TextField itemNameField, quantityField;
    @FXML
    private ComboBox<String> unitComboBox;
    @FXML
    private TableView<GroceryRequest> requestTable;
    @FXML
    private TableColumn<GroceryRequest, String> itemNameColumn, unitColumn, requestDateColumn;
    @FXML
    private TableColumn<GroceryRequest, Double> quantityColumn;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        itemNameColumn.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        unitColumn.setCellValueFactory(new PropertyValueFactory<>("unit"));
        requestDateColumn.setCellValueFactory(new PropertyValueFactory<>("requestDate"));
        unitComboBox.getItems().addAll("kg", "litre", "piece", "dozen");
        unitComboBox.setValue("kg");
        ArrayList<GroceryRequest> requests = BinaryFileUtil.readList(DataFiles.GROCERY);
        requestTable.getItems().setAll(requests);
    }

    @FXML
    public void onSendRequestClick(ActionEvent actionEvent) {
        String item = itemNameField.getText().trim();
        String unit = unitComboBox.getValue();
        if (item.isEmpty() || unit == null) {
            StatusUtil.error(statusLabel, "Please enter item name and select a unit");
            return;
        }
        double quantity;
        try {
            quantity = Double.parseDouble(quantityField.getText().trim());
            if (quantity <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            StatusUtil.error(statusLabel, "Enter valid amount");
            return;
        }
        ArrayList<GroceryRequest> requests = BinaryFileUtil.readList(DataFiles.GROCERY);
        requests.add(new GroceryRequest(item, quantity, unit, LocalDate.now().toString()));
        BinaryFileUtil.saveList(DataFiles.GROCERY, requests);
        requestTable.getItems().setAll(requests);
        itemNameField.clear();
        quantityField.clear();
        StatusUtil.success(statusLabel, "Request Sent");
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/kitchen-dashboard-view.fxml",
                "Kitchen Manager Dashboard");
    }
}
