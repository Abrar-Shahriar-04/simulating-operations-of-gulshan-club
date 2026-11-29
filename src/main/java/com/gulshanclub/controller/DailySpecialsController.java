package com.gulshanclub.controller;

import com.gulshanclub.model.FoodItem;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.util.List;
import java.util.stream.Collectors;

/** Kitchen Manager, Goal-7: Manage Daily Specials. */
public class DailySpecialsController extends BaseController {
    @FXML private ComboBox<String> dishBox;
    @FXML private TextField priceField;

    @FXML
    public void initialize() {
        dishBox.getItems().setAll(FoodItem.loadAll().stream().map(FoodItem::getName).collect(Collectors.toList()));
    }

    @FXML
    private void handleSetSpecial() {
        String dish = dishBox.getValue();
        double price;
        try {
            price = Double.parseDouble(priceField.getText().trim());
            if (dish == null || price <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            showError("Select a dish and enter a valid positive price");
            return;
        }
        List<FoodItem> all = FoodItem.loadAll();
        FoodItem target = null;
        for (FoodItem f : all) {
            if (f.getName().equals(dish)) target = f;
        }
        if (target == null) {
            showError("Item not found in main menu file");
            return;
        }
        target.setSpecial(true);
        target.setSpecialPrice(price);
        FoodItem.saveAll(all);
        priceField.clear();
        showInfo("Today's special set successfully");
    }
}
