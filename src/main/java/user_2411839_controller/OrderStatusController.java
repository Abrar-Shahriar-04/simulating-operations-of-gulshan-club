package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import user_2411839_model.KitchenOrder;
import util.BinaryFileUtil;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

import java.util.ArrayList;

/** Kitchen Manager, Goal-8: Track Order Status. */
public class OrderStatusController {
    @FXML
    private TableView<KitchenOrder> orderTable;
    @FXML
    private TableColumn<KitchenOrder, String> orderIdColumn, tableNoColumn, itemsColumn, statusColumn;
    @FXML
    private ComboBox<String> statusComboBox;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        orderIdColumn.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        tableNoColumn.setCellValueFactory(new PropertyValueFactory<>("tableNo"));
        itemsColumn.setCellValueFactory(new PropertyValueFactory<>("items"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusComboBox.getItems().addAll("Cooking", "Ready");
        ArrayList<KitchenOrder> orders = BinaryFileUtil.readList(DataFiles.ORDERS);
        orderTable.getItems().setAll(orders);
    }

    @FXML
    public void onUpdateStatusClick(ActionEvent actionEvent) {
        KitchenOrder selected = orderTable.getSelectionModel().getSelectedItem();
        String status = statusComboBox.getValue();
        if (selected == null) {
            StatusUtil.error(statusLabel, "Please select an order from the table");
            return;
        }
        if (status == null) {
            StatusUtil.error(statusLabel, "Select a Status to Update");
            return;
        }
        ArrayList<KitchenOrder> orders = BinaryFileUtil.readList(DataFiles.ORDERS);
        KitchenOrder target = null;
        for (KitchenOrder o : orders) {
            if (o.getOrderId().equals(selected.getOrderId())) {
                target = o;
            }
        }
        if (target == null) {
            orderTable.getItems().setAll(orders);
            StatusUtil.error(statusLabel, "Order no longer exists");
            return;
        }
        target.setStatus(status);
        BinaryFileUtil.saveList(DataFiles.ORDERS, orders);
        orderTable.getItems().setAll(orders);
        StatusUtil.success(statusLabel, "Order " + target.getOrderId() + " is now " + status);
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/kitchen-dashboard-view.fxml",
                "Kitchen Manager Dashboard");
    }
}
