package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import user_2411839.User;
import util.SceneSwitcher;

public class KitchenDashboardController {

    @FXML
    private Label userLabel;

    @FXML
    public void initialize() {
        User user = User.getCurrentUser();
        if (user != null) {
            userLabel.setText(user.getName() + " (ID " + user.getId() + ")");
        }
    }

    @FXML
    public void onStockClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/kitchen-stock-view.fxml",
                "Check Kitchen Stock");
    }

    @FXML
    public void onAvailabilityClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/menu-availability-view.fxml",
                "Update Item Availability");
    }

    @FXML
    public void onHygieneClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/hygiene-log-view.fxml",
                "Kitchen Hygiene Log");
    }

    @FXML
    public void onGroceryClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/grocery-request-view.fxml",
                "Grocery Request");
    }

    @FXML
    public void onDutyScheduleClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/duty-schedule-view.fxml",
                "Staff Duty Schedule");
    }

    @FXML
    public void onMealChartClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/meal-chart-view.fxml",
                "Daily Meal Summary Chart");
    }

    @FXML
    public void onDailySpecialClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/daily-special-view.fxml",
                "Manage Daily Specials");
    }

    @FXML
    public void onOrderStatusClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/order-status-view.fxml",
                "Track Order Status");
    }

    @FXML
    public void onLogOutClick(ActionEvent actionEvent) {
        User user = User.getCurrentUser();
        if (user != null) {
            user.logOut();
        }
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/login-view.fxml",
                "Login");
    }
}
