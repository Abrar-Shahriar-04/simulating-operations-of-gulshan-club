package com.gulshanclub.util;

import com.gulshanclub.model.User;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public final class SceneNavigator {
    private static User currentUser;

    private SceneNavigator() {}

    public static User getCurrentUser() { return currentUser; }
    public static void setCurrentUser(User user) { currentUser = user; }

    public static void switchTo(Node source, String fxml) {
        showScene((Stage) source.getScene().getWindow(), fxml);
    }

    public static void showScene(Stage stage, String fxml) {
        try {
            Parent root = FXMLLoader.load(SceneNavigator.class.getResource("/fxml/" + fxml));
            stage.setScene(new Scene(root));
            stage.sizeToScene();
            stage.centerOnScreen();
        } catch (IOException e) {
            throw new RuntimeException("Cannot load " + fxml, e);
        }
    }

    public static String dashboardFor(User user) {
        if (user == null) return "Login.fxml";
        switch (user.getRole()) {
            case "KITCHEN_MANAGER": return "KitchenDashboard.fxml";
            case "HR_MANAGER": return "HRDashboard.fxml";
            default: return "Login.fxml";
        }
    }
}
