package com.example.gulshanclubmanagement;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class loginViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> userTypeComboBox;
    @javafx.fxml.FXML
    private TextField userIDTextField;
    @javafx.fxml.FXML
    private PasswordField passwordPasswordField;
    @javafx.fxml.FXML
    private AnchorPane mainPane;

    @javafx.fxml.FXML
    public void initialize() {
        userTypeComboBox.getItems().addAll("Club President", "Club Member", "Library Assistant", "Security Guard", "Kitchen Manager", "HR Manager", "Club Receptionist", "Restaurant Manager");

    }




    @javafx.fxml.FXML
    public void LoginButtonOnAction(ActionEvent actionEvent) throws IOException {
        if (userIDTextField.getText().isEmpty() || passwordPasswordField.getText().isEmpty() || userTypeComboBox.getValue().isEmpty()){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill all the information");
            a.showAndWait();
            return;
        }


        int userId;
        try{
            userId=Integer.parseInt(userIDTextField.getText());
        }

        catch (Exception e){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("User ID must be an Integer");
            a.showAndWait();
            return;

        }

        if (userId<=0){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("User ID must be a positive Integer");
            a.showAndWait();
            return;
        }

        if (userIDTextField.getText().length()!=7) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("UserID must be 7 digits");
            a.showAndWait();
            return;
        }


        if (passwordPasswordField.getText().length() < 13){
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("The length of the password must be at least 13 characters");
            a.showAndWait();
            return;
        }


        if (userTypeComboBox.getValue().equals("Library Assistant")){
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/gulshanclubmanagement/Md_Atikul_Islam_2521757/LibraryAssistantDashboard.fxml"));
            Node node=fxmlLoader.load();
            mainPane.getChildren().setAll(node);

        }

        else if (userTypeComboBox.getValue().equals("Security Guard")) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/gulshanclubmanagement/Md_Atikul_Islam_2521757/SecurityGuardDashboard.fxml"));
            Node node = fxmlLoader.load();
            mainPane.getChildren().setAll(node);
        }

        else if (userTypeComboBox.getValue().equals("Club Receptionist")) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/gulshanclubmanagement/Abrar_2530766/Club_Receptionist/receptionist_dashboard.fxml"));
            Node node = fxmlLoader.load();
            mainPane.getChildren().setAll(node);
        }

        else if (userTypeComboBox.getValue().equals("Restaurant Manager")) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/gulshanclubmanagement/Abrar_2530766/Club_Restaurant_Manager/restaurant_manager_dashboard.fxml"));
            Node node = fxmlLoader.load();
            mainPane.getChildren().setAll(node);
        }







    }
}