package com.gulshanclub.controller;

import com.gulshanclub.model.FoodItem;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

import java.util.List;
import java.util.stream.Collectors;

/** Kitchen Manager, Goal-2: Update Item Availability. */
public class MenuAvailabilityController extends BaseController {
    @FXML private ComboBox<String> foodBox;
    @FXML private Label currentStatusLabel;
    @FXML private CheckBox outOfStockCheck;

    @FXML
    public void initialize() {
        foodBox.getItems().setAll(FoodItem.loadAll().stream().map(FoodItem::getName).collect(Collectors.toList()));
    }

    @FXML
    private void handleSelect() {
        String name = foodBox.getValue();
        if (name == null) return;
        for (FoodItem f : FoodItem.loadAll()) {
            if (f.getName().equals(name)) {
                currentStatusLabel.setText("Current status: " + (f.isAvailable() ? "Available" : "Out of stock"));
                outOfStockCheck.setSelected(!f.isAvailable());
            }
        }
    }

    @FXML
    private void handleUpdate() {
        String name = foodBox.getValue();
        if (name == null) {
            showError("Please select an item first");
            return;
        }
        List<FoodItem> all = FoodItem.loadAll();
        FoodItem target = null;
        for (FoodItem f : all) {
            if (f.getName().equals(name)) target = f;
        }
        if (target == null) {
            showError("Item not found in menu database");
            return;
        }
        target.setAvailable(!outOfStockCheck.isSelected());
        FoodItem.saveAll(all);
        handleSelect();
        showInfo("Status updated successfully");
    }
}
