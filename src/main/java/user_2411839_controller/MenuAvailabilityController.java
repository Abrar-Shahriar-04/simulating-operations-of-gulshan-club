package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import user_2411839_model.FoodItem;
import util.BinaryFileUtil;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

import java.util.ArrayList;

/** Kitchen Manager, Goal-2: Update Item Availability. */
public class MenuAvailabilityController {
    @FXML
    private ComboBox<String> foodComboBox;
    @FXML
    private CheckBox outOfStockCheckBox;
    @FXML
    private Label currentStatusLabel, statusLabel;
    @FXML
    private TableView<FoodItem> menuTable;
    @FXML
    private TableColumn<FoodItem, String> itemNameColumn, categoryColumn;
    @FXML
    private TableColumn<FoodItem, Double> priceColumn;
    @FXML
    private TableColumn<FoodItem, Boolean> availableColumn;

    @FXML
    public void initialize() {
        itemNameColumn.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        availableColumn.setCellValueFactory(new PropertyValueFactory<>("available"));

        ArrayList<FoodItem> menuList = BinaryFileUtil.readList(DataFiles.MENU);
        for (FoodItem f : menuList) {
            foodComboBox.getItems().add(f.getItemName());
        }
        menuTable.getItems().setAll(menuList);
    }

    @FXML
    public void onFoodSelect(ActionEvent actionEvent) {
        String name = foodComboBox.getValue();
        if (name == null) {
            return;
        }
        ArrayList<FoodItem> menuList = BinaryFileUtil.readList(DataFiles.MENU);
        for (FoodItem f : menuList) {
            if (f.getItemName().equals(name)) {
                currentStatusLabel.setText("Current status: " + (f.isAvailable() ? "Available" : "Out of stock"));
                outOfStockCheckBox.setSelected(!f.isAvailable());
            }
        }
    }

    @FXML
    public void onUpdateStatusClick(ActionEvent actionEvent) {
        String name = foodComboBox.getValue();
        if (name == null) {
            StatusUtil.error(statusLabel, "Please select an item first");
            return;
        }
        ArrayList<FoodItem> menuList = BinaryFileUtil.readList(DataFiles.MENU);
        FoodItem target = null;
        for (FoodItem f : menuList) {
            if (f.getItemName().equals(name)) {
                target = f;
            }
        }
        if (target == null) {
            StatusUtil.error(statusLabel, "Item not found in menu database");
            return;
        }
        target.setAvailable(!outOfStockCheckBox.isSelected());
        BinaryFileUtil.saveList(DataFiles.MENU, menuList);
        menuTable.getItems().setAll(menuList);
        currentStatusLabel.setText("Current status: " + (target.isAvailable() ? "Available" : "Out of stock"));
        StatusUtil.success(statusLabel, "Status updated successfully");
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/kitchen-dashboard-view.fxml",
                "Kitchen Manager Dashboard");
    }
}
