package com.example.imtiaz_2520903.commonclass;

import javafx.scene.control.Alert;

public class AlertUntil {

    public static void infoAlert(String message){
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Information:");
        a.setContentText(message);
        a.showAndWait();
    }

    public static void errorAlert(String message){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle("Error:");
        a.setContentText(message);
        a.showAndWait();

    }

}