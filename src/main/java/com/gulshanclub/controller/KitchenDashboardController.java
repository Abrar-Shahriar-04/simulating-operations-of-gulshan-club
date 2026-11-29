package com.gulshanclub.controller;

import com.gulshanclub.model.User;
import com.gulshanclub.util.SceneNavigator;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class KitchenDashboardController extends BaseController {
    @FXML private Label welcomeLabel;

    @FXML
    public void initialize() {
        User user = SceneNavigator.getCurrentUser();
        if (user != null) welcomeLabel.setText("Welcome, " + user.getName() + " (ID " + user.getId() + ")");
    }
}
