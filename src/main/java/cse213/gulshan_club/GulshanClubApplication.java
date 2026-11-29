package cse213.gulshan_club;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class GulshanClubApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        DataSeeder.seedIfMissing();
        FXMLLoader fxmlLoader = new FXMLLoader(GulshanClubApplication.class.getResource("/user2411839/login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1080, 680);
        stage.setTitle("Gulshan Club");
        stage.setScene(scene);
        stage.show();
    }
}
