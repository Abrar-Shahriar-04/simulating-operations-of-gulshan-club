package com.example.gulshanclubmanagement.Md_Atikul_Islam_2521757;

import com.example.gulshanclubmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class RenewIssuedBookController
{
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, String> authorTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, LocalDate> dueDateTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, String> issueStatusTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, Integer> renewCountTC;
    @javafx.fxml.FXML
    private TableView<IssueRecord> renewTV;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, String> titleTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, LocalDate> returnDateTC;
    @javafx.fxml.FXML
    private TextField authorTF;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, LocalDate> issueDateTC;
    @javafx.fxml.FXML
    private AnchorPane mainPane;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, String> contactNoTC;
    @javafx.fxml.FXML
    private TextField titleTF;
    @javafx.fxml.FXML
    private TextField contactNoTF;

    ArrayList<IssueRecord> a=new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        contactNoTC.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));
        titleTC.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorTC.setCellValueFactory(new PropertyValueFactory<>("author"));
        issueDateTC.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        dueDateTC.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        returnDateTC.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        issueStatusTC.setCellValueFactory(new PropertyValueFactory<>("issueStatus"));
        renewCountTC.setCellValueFactory(new PropertyValueFactory<>("renewCount"));



        File f=new File("IssueRecord.bin");
        FileInputStream fis;
        ObjectInputStream ois=null;
        try{
            fis=new FileInputStream(f);
            ois=new ObjectInputStream(fis);
            if (f.exists()){
                IssueRecord v;
                while(true) {
                    try{
                        v = (IssueRecord) ois.readObject();
                        renewTV.getItems().add(v);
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
    public void renewButtonOA(ActionEvent actionEvent) {
        if (titleTF.getText().isEmpty() || authorTF.getText().isEmpty() || contactNoTF.getText().isEmpty()){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill the required fields");
            a.showAndWait();
            return;
        }

        for (IssueRecord b:a){
            if (b.getTitle().equals(titleTF.getText()) && b.getAuthor().equals(authorTF.getText()) && b.getContactNumber().equals(contactNoTF.getText())){
                if (b.getDueDate().isBefore(LocalDate.now())){
                    Alert a=new Alert(Alert.AlertType.ERROR);
                    a.setContentText("Overdue book cannot be renewed. Please return the book first");
                    a.showAndWait();
                    return;
                }
            }
        }

        boolean check1=false;
        boolean check2=false;

        for (IssueRecord b:a){
            if (b.getTitle().equals(titleTF.getText()) && b.getAuthor().equals(authorTF.getText()) && b.getContactNumber().equals(contactNoTF.getText())){
                check1=true;
                if (b.getIssueStatus().equals("Issued")){
                    check2=true;
                }
            }
        }

        if (check1==true && check2==false){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("The book is not issued.");
            a.showAndWait();
            return;
        }

        if (check1==false && check2==false){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("The given informations are wrong.");
            a.showAndWait();
            return;
        }

        for (IssueRecord b:a){
            if (b.getTitle().equals(titleTF.getText()) && b.getAuthor().equals(authorTF.getText()) && b.getContactNumber().equals(contactNoTF.getText()) && b.getIssueStatus().equals("Issued")){
                if (b.getRenewCount()<=2){
                    b.setDueDate(LocalDate.now().plusDays(7));
                    b.setRenewCount(b.getRenewCount()+1);
                    Alert a=new Alert(Alert.AlertType.INFORMATION);
                    a.setContentText("Book renewed successfully.");
                    a.showAndWait();
                }
                else {
                    Alert a=new Alert(Alert.AlertType.ERROR);
                    a.setContentText("Maximum renewal limit reached.");
                    a.showAndWait();
                    return;
                }
            }
        }


        File f=new File("IssueRecord.bin");
        FileOutputStream fosI;
        ObjectOutputStream oosI=null;
        try {
            fosI = new FileOutputStream(f, false);
            oosI = new ObjectOutputStream(fosI);

            renewTV.getItems().clear();
            for (IssueRecord x:a){
                oosI.writeObject(x);
                renewTV.getItems().add(x);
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