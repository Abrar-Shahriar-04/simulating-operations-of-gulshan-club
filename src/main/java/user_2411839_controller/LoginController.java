package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import user_2411839.HRManager;
import user_2411839.KitchenManager;
import user_2411839.User;
import util.SceneSwitcher;

/** Process-1: Login (common process). */
public class LoginController {

    @FXML
    private TextField userIdField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    @FXML
    private Button loginButton;

    private int failedAttempts = 0;

    @FXML
    public void onLoginClick(ActionEvent actionEvent) {
        String userId = userIdField.getText().trim();
        String password = passwordField.getText();

        if (!userId.matches("\\d{4}|\\d{7}")) {
            messageLabel.setText("ID must be exactly 4 or 7 digits.");
            passwordField.clear();
            return;
        }
        if (!password.matches("^(?=.*[A-Za-z])(?=.*\\d).{8,}$")) {
            messageLabel.setText("Password must be at least 8 characters with letters and digits.");
            passwordField.clear();
            return;
        }

        User user = User.verifyLogin(Integer.parseInt(userId), password);
        if (user == null) {
            failedAttempts++;
            passwordField.clear();
            if (failedAttempts > 5) {
                loginButton.setDisable(true);
                messageLabel.setText("Too many failed attempts. Login is locked.");
            } else {
                messageLabel.setText("Incorrect ID or Password.");
            }
            return;
        }

        User.setCurrentUser(user);
        if (user instanceof KitchenManager) {
            SceneSwitcher.switchScene(actionEvent,
                    "/user2411839/KitchenManager/kitchen-dashboard-view.fxml",
                    "Kitchen Manager Dashboard");
        } else if (user instanceof HRManager) {
            SceneSwitcher.switchScene(actionEvent,
                    "/user2411839/HRManager/hr-dashboard-view.fxml",
                    "HR Manager Dashboard");
        } else {
            messageLabel.setText("This role is not available in this module.");
        }
    }
}
