package com.example.gulshanclubmanagement.Md_Atikul_Islam_2521757;

import com.example.gulshanclubmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class SearchInventoryController
{
    @javafx.fxml.FXML
    private TableView<Book> bookTV;
    @javafx.fxml.FXML
    private TableColumn<Book, String> authorTC;
    @javafx.fxml.FXML
    private TableColumn<Book, String> titleTC;
    @javafx.fxml.FXML
    private TextField authorTF;
    @javafx.fxml.FXML
    private TableColumn<Book, Integer> totalCopiesTC;
    @javafx.fxml.FXML
    private TableColumn<Book, Integer> availableCopies;
    @javafx.fxml.FXML
    private TableColumn<Book, String> categoryTC;
    @javafx.fxml.FXML
    private AnchorPane mainPane;
    @javafx.fxml.FXML
    private TextField titleTF;

    ArrayList<Book> a=new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        titleTC.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorTC.setCellValueFactory(new PropertyValueFactory<>("author"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        totalCopiesTC.setCellValueFactory(new PropertyValueFactory<>("totalCopies"));
        availableCopies.setCellValueFactory(new PropertyValueFactory<>("availableCopies"));

        File f=new File("Book.bin");
        FileInputStream fis;
        ObjectInputStream ois=null;
        try{
            fis=new FileInputStream(f);
            ois=new ObjectInputStream(fis);
            if (f.exists()){
                Book v;
                while(true) {
                    try{
                        v = (Book) ois.readObject();
                        bookTV.getItems().add(v);
                        a.add(v);
                    }
                    catch(Exception e){
                        break;
                    }
                }
            }
        }

        catch (Exception e){
            if(ois!=null) {
                try {
                    ois.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

    }


    @javafx.fxml.FXML
    public void searchButtonOA(ActionEvent actionEvent) {
        if (titleTF.getText().isEmpty() || authorTF.getText().isEmpty()){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill the required fields");
            a.showAndWait();
            return;
        }

        bookTV.getItems().clear();
        for (Book p:a){
            if (p.getTitle().equals(titleTF.getText()) && p.getAuthor().equals(authorTF.getText())){
                bookTV.getItems().add(p);
                return;
            }
        }

        Alert a=new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("The book is not in the Inventory");
        a.showAndWait();
        return;
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Md_Atikul_Islam_2521757/LibraryAssistantDashboard.fxml"));
        Node node=fxmlLoader.load();
        mainPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void resetButtonOA(ActionEvent actionEvent) {
        bookTV.getItems().clear();
        for (Book p : a) {
            bookTV.getItems().add(p);
        }
    }
}