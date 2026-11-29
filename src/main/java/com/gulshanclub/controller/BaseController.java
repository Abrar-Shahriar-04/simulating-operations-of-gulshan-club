package com.gulshanclub.controller;

import com.gulshanclub.util.SceneNavigator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;

/** Shared helpers (alerts + navigation) for every controller. */
public abstract class BaseController {

    protected void showError(String message) { show(Alert.AlertType.ERROR, "Error", message); }
    protected void showInfo(String message) { show(Alert.AlertType.INFORMATION, "Information", message); }

    private void show(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type, message);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    protected static boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }

    /** Back button on every page: returns to the dashboard of the logged-in user. */
    @FXML
    public void goBack(ActionEvent event) {
        SceneNavigator.switchTo((Node) event.getSource(),
                SceneNavigator.dashboardFor(SceneNavigator.getCurrentUser()));
    }

    /** Dashboard buttons store the target FXML file name in their userData. */
    @FXML
    public void openPage(ActionEvent event) {
        Node node = (Node) event.getSource();
        SceneNavigator.switchTo(node, (String) node.getUserData());
    }

    @FXML
    public void logout(ActionEvent event) {
        SceneNavigator.setCurrentUser(null);
        SceneNavigator.switchTo((Node) event.getSource(), "Login.fxml");
    }
}
