package com.example.gulshanclubmanagement.Md_Atikul_Islam_2521757;

import com.example.gulshanclubmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class LibraryAssistantDashboardController
{
    @javafx.fxml.FXML
    private AnchorPane mainPane;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void ProcessBookReturnButtonOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Md_Atikul_Islam_2521757/ProcessBookReturn.fxml"));
        Node node=fxmlLoader.load();
        mainPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void UpdateBookCategoryTagOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Md_Atikul_Islam_2521757/UpdateBookCategoryTag.fxml"));
        Node node=fxmlLoader.load();
        mainPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void AddNewBookButtonOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Md_Atikul_Islam_2521757/AddNewBook.fxml"));
        Node node=fxmlLoader.load();
        mainPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void SignOutButtonOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login-view.fxml"));
        Node node=fxmlLoader.load();
        mainPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void IssueBookButtonOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Md_Atikul_Islam_2521757/IssueBook.fxml"));
        Node node=fxmlLoader.load();
        mainPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void RenewIssuedBookButtonOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Md_Atikul_Islam_2521757/RenewIssuedBook.fxml"));
        Node node=fxmlLoader.load();
        mainPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void TrackBookDonationEntryButtonOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Md_Atikul_Islam_2521757/TrackBookDonationEntry.fxml"));
        Node node=fxmlLoader.load();
        mainPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void SearchInventoryButtonOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Md_Atikul_Islam_2521757/SearchInventory.fxml"));
        Node node=fxmlLoader.load();
        mainPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void RemoveDamagedBookButtonOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Md_Atikul_Islam_2521757/RemoveDamagedBook.fxml"));
        Node node=fxmlLoader.load();
        mainPane.getChildren().setAll(node);
    }
}