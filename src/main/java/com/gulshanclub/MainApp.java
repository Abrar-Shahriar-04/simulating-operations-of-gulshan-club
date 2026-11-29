package com.gulshanclub;

import com.gulshanclub.util.FileManager;
import com.gulshanclub.util.SceneNavigator;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) {
        FileManager.init();
        stage.setTitle("Gulshan Club Management System");
        SceneNavigator.showScene(stage, "Login.fxml");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
