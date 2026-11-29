package com.gulshanclub.controller;

import com.gulshanclub.model.GroceryRequest;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.util.List;

/** Kitchen Manager, Goal-4: Grocery Request. */
public class GroceryRequestController extends BaseController {
    @FXML private TextField itemField, quantityField;
    @FXML private ComboBox<String> unitBox;
    @FXML private TableView<GroceryRequest> requestTable;

    private final ObservableList<GroceryRequest> requests = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        unitBox.getItems().setAll("kg", "litre", "piece", "dozen");
        unitBox.getSelectionModel().selectFirst();
        requestTable.setItems(requests);
        requests.setAll(GroceryRequest.loadAll());
    }

    @FXML
    private void handleSend() {
        String item = itemField.getText().trim();
        String unit = unitBox.getValue();
        if (item.isEmpty() || unit == null) {
            showError("Please enter item name and select a unit");
            return;
        }
        double quantity;
        try {
            quantity = Double.parseDouble(quantityField.getText().trim());
            if (quantity <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            showError("Enter valid amount");
            quantityField.clear();
            return;
        }
        List<GroceryRequest> all = GroceryRequest.loadAll();
        all.add(new GroceryRequest(item, quantity, unit, LocalDate.now().toString()));
        GroceryRequest.saveAll(all);
        requests.setAll(all);
        itemField.clear();
        quantityField.clear();
        showInfo("Request Sent");
    }
}
