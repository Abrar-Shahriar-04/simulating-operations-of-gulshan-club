package com.gulshanclub.controller;

import com.gulshanclub.model.Order;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;

import java.util.List;

/** Kitchen Manager, Goal-8: Track Order Status. */
public class OrderStatusController extends BaseController {
    @FXML private TableView<Order> orderTable;
    @FXML private ComboBox<String> statusBox;

    private final ObservableList<Order> orders = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        statusBox.getItems().setAll("Cooking", "Ready");
        orderTable.setItems(orders);
        orders.setAll(Order.loadAll());
    }

    @FXML
    private void handleUpdate() {
        Order selected = orderTable.getSelectionModel().getSelectedItem();
        String status = statusBox.getValue();
        if (selected == null) {
            showError("Please select an order from the table");
            return;
        }
        if (status == null) {
            showError("Select a Status to Update");
            return;
        }
        List<Order> all = Order.loadAll();
        Order target = null;
        for (Order o : all) {
            if (o.getOrderId().equals(selected.getOrderId())) target = o;
        }
        if (target == null) {
            showError("Order no longer exists");
            orders.setAll(all);
            return;
        }
        target.setStatus(status);
        Order.saveAll(all);
        orders.setAll(all);
        showInfo("Order " + target.getOrderId() + " is now " + status);
    }
}
