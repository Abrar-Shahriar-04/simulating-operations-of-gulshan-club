package com.example.gulshanclubmanagement.Md_Atikul_Islam_2521757;

import com.example.gulshanclubmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.*;
import java.util.ArrayList;

public class AddNewBookController
{
    @javafx.fxml.FXML
    private TextField authorTF;
    @javafx.fxml.FXML
    private TextField totalCopiesTF;
    @javafx.fxml.FXML
    private ComboBox<String> categoryCB;
    @javafx.fxml.FXML
    private AnchorPane mainPane;
    @javafx.fxml.FXML
    private TextField titleTF;

    ArrayList<Book> a=new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        categoryCB.getItems().addAll("Fiction", "Non-Fiction", "Science/Tech", "History", "Biography", "Religion", "Children");


    }

    @javafx.fxml.FXML
    public void addButtonOA(ActionEvent actionEvent) {
        if (titleTF.getText().isEmpty() || authorTF.getText().isEmpty() || totalCopiesTF.getText().isEmpty() || categoryCB.getValue().isEmpty()){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Required fields can not be empty");
            a.showAndWait();
            return;
        }

        if (titleTF.getText().length() <2 || authorTF.getText().length() <2){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Title and Author can not be less than 2 characters");
            a.showAndWait();
            return;
        }

        try{
            int p=Integer.parseInt(totalCopiesTF.getText());
        }
        catch (Exception e){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Total Copies can not be text");
            a.showAndWait();
            return;
        }

        if (Integer.parseInt(totalCopiesTF.getText()) <=0){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Total Copies can not be zero or negative number");
            a.showAndWait();
            return;
        }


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

        for (Book t:a){
            if (t.getTitle().equals(titleTF.getText()) && t.getAuthor().equals(authorTF.getText())){
                Alert a=new Alert(Alert.AlertType.ERROR);
                a.setContentText("This book already exists in the inventory");
                a.showAndWait();
                return;
            }
        }

        //Book(String title, String author, String category, int totalCopies, int availableCopies)

        Book c=new Book(titleTF.getText(), authorTF.getText(), categoryCB.getValue(), Integer.parseInt(totalCopiesTF.getText()), Integer.parseInt(totalCopiesTF.getText()));

        File p=new File("Book.bin");
        FileOutputStream fos;
        ObjectOutputStream oos=null;
        try {
            if (p.exists()) {
                fos = new FileOutputStream(p, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(p);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(c);
            oos.close();
            Alert a=new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("The Book is added succesfully.");
            a.showAndWait();
            return;

        } catch (Exception e) {
            if(oos!=null) {
                try {
                    oos.close();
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
}