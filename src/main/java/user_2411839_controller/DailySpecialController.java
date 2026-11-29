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

/** Kitchen Manager, Goal-7: Manage Daily Specials. */
public class DailySpecialController {
    @FXML
    private ComboBox<String> dishComboBox;
    @FXML
    private TextField specialPriceField;
    @FXML
    private TableView<FoodItem> specialTable;
    @FXML
    private TableColumn<FoodItem, String> itemNameColumn;
    @FXML
    private TableColumn<FoodItem, Double> priceColumn, specialPriceColumn;
    @FXML
    private TableColumn<FoodItem, Boolean> specialColumn;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        itemNameColumn.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        specialColumn.setCellValueFactory(new PropertyValueFactory<>("special"));
        specialPriceColumn.setCellValueFactory(new PropertyValueFactory<>("specialPrice"));
        ArrayList<FoodItem> menuList = BinaryFileUtil.readList(DataFiles.MENU);
        for (FoodItem f : menuList) {
            dishComboBox.getItems().add(f.getItemName());
        }
        specialTable.getItems().setAll(menuList);
    }

    @FXML
    public void onSetSpecialClick(ActionEvent actionEvent) {
        String dish = dishComboBox.getValue();
        double price;
        try {
            price = Double.parseDouble(specialPriceField.getText().trim());
            if (dish == null || price <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            StatusUtil.error(statusLabel, "Select a dish and enter a valid positive price");
            return;
        }
        ArrayList<FoodItem> menuList = BinaryFileUtil.readList(DataFiles.MENU);
        FoodItem target = null;
        for (FoodItem f : menuList) {
            if (f.getItemName().equals(dish)) {
                target = f;
            }
        }
        if (target == null) {
            StatusUtil.error(statusLabel, "Item not found in main menu file");
            return;
        }
        target.setSpecial(true);
        target.setSpecialPrice(price);
        BinaryFileUtil.saveList(DataFiles.MENU, menuList);
        specialTable.getItems().setAll(menuList);
        specialPriceField.clear();
        StatusUtil.success(statusLabel, "Today's special set successfully");
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/kitchen-dashboard-view.fxml",
                "Kitchen Manager Dashboard");
    }
}
