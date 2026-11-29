package com.gulshanclub.controller;

import com.gulshanclub.model.StockItem;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

/** Kitchen Manager, Goal-1: Check Kitchen Stock. */
public class KitchenStockController extends BaseController {
    @FXML private ComboBox<String> categoryBox;
    @FXML private TextField searchField;
    @FXML private TableView<StockItem> stockTable;

    private final ObservableList<StockItem> shown = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        stockTable.setItems(shown);
        Set<String> categories = new TreeSet<>();
        for (StockItem s : StockItem.loadAll()) categories.add(s.getCategory());
        categoryBox.getItems().add("All");
        categoryBox.getItems().addAll(categories);
        categoryBox.getSelectionModel().selectFirst();
        shown.setAll(byCategory());
    }

    private List<StockItem> byCategory() {
        String c = categoryBox.getValue();
        return StockItem.loadAll().stream()
                .filter(s -> c == null || c.equals("All") || s.getCategory().equals(c))
                .collect(Collectors.toList());
    }

    @FXML
    private void handleCategory() {
        searchField.clear();
        shown.setAll(byCategory());
    }

    @FXML
    private void handleSearch() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty() || !keyword.matches("[A-Za-z ]+")) {
            showError("Please enter a valid item name");
            return;
        }
        List<StockItem> result = byCategory().stream()
                .filter(s -> s.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
        if (result.isEmpty()) {
            showError("No matching items found");
            return;
        }
        shown.setAll(result);
    }

    @FXML
    private void handleReset() {
        searchField.clear();
        shown.setAll(byCategory());
    }
}
