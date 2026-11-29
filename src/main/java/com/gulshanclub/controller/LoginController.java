package com.gulshanclub.controller;

import com.gulshanclub.model.User;
import com.gulshanclub.util.SceneNavigator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/** Process-1: Login (common process, not a goal). */
public class LoginController extends BaseController {
    @FXML private TextField userIdField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;
    @FXML private Button loginButton;

    private int failedAttempts = 0;

    @FXML
    private void handleLogin(ActionEvent event) {
        String id = userIdField.getText().trim();
        String password = passwordField.getText();

        if (!id.matches("\\d{4}|\\d{7}")) {
            errorLabel.setText("ID must be 4 or 7 digits");
            passwordField.clear();
            return;
        }
        if (password.length() < 6) {
            errorLabel.setText("Password must be at least 6 characters");
            passwordField.clear();
            return;
        }

        User found = null;
        for (User u : User.loadAll()) {
            if (u.getId().equals(id) && u.getPassword().equals(password)) {
                found = u;
                break;
            }
        }
        if (found == null) {
            failedAttempts++;
            passwordField.clear();
            if (failedAttempts > 5) {
                loginButton.setDisable(true);
                errorLabel.setText("Too many failed attempts. Login locked.");
            } else {
                errorLabel.setText("Incorrect ID or Password");
            }
            return;
        }
        SceneNavigator.setCurrentUser(found);
        SceneNavigator.switchTo((Node) event.getSource(), SceneNavigator.dashboardFor(found));
    }
}
