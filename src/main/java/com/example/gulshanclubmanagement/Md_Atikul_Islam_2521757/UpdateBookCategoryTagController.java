package com.example.gulshanclubmanagement.Md_Atikul_Islam_2521757;

import com.example.gulshanclubmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.*;
import java.util.ArrayList;

public class UpdateBookCategoryTagController
{
    @javafx.fxml.FXML
    private TableView<Book> bookTV;
    @javafx.fxml.FXML
    private TableColumn<Book, String> authorTC;
    @javafx.fxml.FXML
    private TableColumn<Book, String> titleTC;
    @javafx.fxml.FXML
    private ComboBox<String> oldCategoryCB;
    @javafx.fxml.FXML
    private ComboBox<String> newCategoryCB;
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

        oldCategoryCB.getItems().addAll("Fiction", "Non-Fiction", "Science/Tech", "History", "Biography", "Religion", "Children");
        newCategoryCB.getItems().addAll("Fiction", "Non-Fiction", "Science/Tech", "History", "Biography", "Religion", "Children");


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
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Md_Atikul_Islam_2521757/LibraryAssistantDashboard.fxml"));
        Node node=fxmlLoader.load();
        mainPane.getChildren().setAll(node);

    }

    @javafx.fxml.FXML
    public void updateCategoryButtonOA(ActionEvent actionEvent) {
        if (titleTF.getText().isEmpty() || authorTF.getText().isEmpty() || oldCategoryCB.getValue().isEmpty() || newCategoryCB.getValue().isEmpty()){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill the required fields");
            a.showAndWait();
            return;
        }


        boolean check=false;

        for (Book j : a){
            if (j.getTitle().equals(titleTF.getText()) && j.getAuthor().equals(authorTF.getText()) && j.getCategory().equals(oldCategoryCB.getValue())){
                check=true;
                if (j.getCategory().equals(newCategoryCB.getValue())){
                    Alert a=new Alert(Alert.AlertType.INFORMATION);
                    a.setContentText("Book is already in this category");
                    a.showAndWait();
                    return;
                }
            }
        }

        if (check==false){
            Alert a=new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("The book doesn’t exist");
            a.showAndWait();
            return;
        }

        for (Book j:a){
            if (j.getTitle().equals(titleTF.getText()) && j.getAuthor().equals(authorTF.getText()) && j.getCategory().equals(oldCategoryCB.getValue())){
                j.setCategory(newCategoryCB.getValue());
                Alert a=new Alert(Alert.AlertType.INFORMATION);
                a.setContentText("Category updated successfully");
                a.showAndWait();
            }

        }


        File f=new File("Book.bin");
        FileOutputStream fosI;
        ObjectOutputStream oosI=null;
        try {
            fosI = new FileOutputStream(f, false);
            oosI = new ObjectOutputStream(fosI);

            bookTV.getItems().clear();
            for (Book x:a){
                oosI.writeObject(x);
                bookTV.getItems().add(x);
            }
            oosI.close();

        } catch (Exception e) {
            if(oosI!=null) {
                try {
                    oosI.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

    }
}