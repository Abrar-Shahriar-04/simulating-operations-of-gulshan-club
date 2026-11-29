package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import user_2411839_model.StockItem;
import util.BinaryFileUtil;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

import java.util.ArrayList;

/** Kitchen Manager, Goal-1: Check Kitchen Stock. */
public class KitchenStockController {
    @FXML
    private ComboBox<String> categoryComboBox;
    @FXML
    private TextField searchField;
    @FXML
    private TableView<StockItem> stockTable;
    @FXML
    private TableColumn<StockItem, String> itemIdColumn, itemNameColumn, categoryColumn, unitColumn;
    @FXML
    private TableColumn<StockItem, Double> quantityColumn;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        itemIdColumn.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        itemNameColumn.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        unitColumn.setCellValueFactory(new PropertyValueFactory<>("unit"));

        ArrayList<StockItem> stockList = BinaryFileUtil.readList(DataFiles.STOCK);
        categoryComboBox.getItems().add("All");
        for (StockItem s : stockList) {
            if (!categoryComboBox.getItems().contains(s.getCategory())) {
                categoryComboBox.getItems().add(s.getCategory());
            }
        }
        categoryComboBox.setValue("All");
        stockTable.getItems().setAll(filterByCategory());
    }

    private ArrayList<StockItem> filterByCategory() {
        ArrayList<StockItem> stockList = BinaryFileUtil.readList(DataFiles.STOCK);
        String category = categoryComboBox.getValue();
        ArrayList<StockItem> result = new ArrayList<>();
        for (StockItem s : stockList) {
            if (category == null || category.equals("All") || s.getCategory().equals(category)) {
                result.add(s);
            }
        }
        return result;
    }

    @FXML
    public void onCategorySelect(ActionEvent actionEvent) {
        searchField.clear();
        stockTable.getItems().setAll(filterByCategory());
        statusLabel.setText("");
    }

    @FXML
    public void onSearchClick(ActionEvent actionEvent) {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty() || !keyword.matches("[A-Za-z ]+")) {
            StatusUtil.error(statusLabel, "Please enter a valid item name");
            return;
        }
        ArrayList<StockItem> matches = new ArrayList<>();
        for (StockItem s : filterByCategory()) {
            if (s.getItemName().toLowerCase().contains(keyword.toLowerCase())) {
                matches.add(s);
            }
        }
        if (matches.isEmpty()) {
            StatusUtil.error(statusLabel, "No matching items found");
            return;
        }
        stockTable.getItems().setAll(matches);
        StatusUtil.success(statusLabel, matches.size() + " item(s) found");
    }

    @FXML
    public void onResetClick(ActionEvent actionEvent) {
        searchField.clear();
        stockTable.getItems().setAll(filterByCategory());
        statusLabel.setText("");
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/kitchen-dashboard-view.fxml",
                "Kitchen Manager Dashboard");
    }
}
