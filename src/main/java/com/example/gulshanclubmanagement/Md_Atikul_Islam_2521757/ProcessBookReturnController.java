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

public class ProcessBookReturnController
{
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, LocalDate> dueDateTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, LocalDate> returnDateTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, LocalDate> issueDateTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, String> authorTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, String> issueStatusTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, Integer> renewCountTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, String> titleTC;
    @javafx.fxml.FXML
    private TextField authorTF;
    @javafx.fxml.FXML
    private AnchorPane mainPane;
    @javafx.fxml.FXML
    private TableView<IssueRecord> processBookReturnTV;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, String> contactNoTC;
    @javafx.fxml.FXML
    private TextField titleTF;
    @javafx.fxml.FXML
    private TextField contactNumberTF;

    ArrayList<IssueRecord> a=new ArrayList<>();
    ArrayList<Book> z=new ArrayList<>();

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
                        processBookReturnTV.getItems().add(v);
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



        File fp=new File("Book.bin");
        FileInputStream fiss;
        ObjectInputStream oiss=null;
        try{
            fiss=new FileInputStream(fp);
            oiss=new ObjectInputStream(fiss);
            if (fp.exists()){
                Book v;
                while(true) {
                    try{
                        v = (Book) oiss.readObject();
                        z.add(v);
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
    public void processBookReturnButtonOA(ActionEvent actionEvent) {
        if (titleTF.getText().isEmpty() || authorTF.getText().isEmpty() || contactNumberTF.getText().isEmpty()){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill the required fields");
            a.showAndWait();
            return;
        }

        Boolean check=false;
        for (IssueRecord d:a){
            if (d.getTitle().equals(titleTF.getText()) && d.getAuthor().equals(authorTF.getText()) && contactNumberTF.getText().equals(d.getContactNumber()) && d.getIssueStatus().equals("Issued")){
                check=true;
            }
        }

        if (check==false){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("The status of the book is not issued or you have typed wrong information");
            a.showAndWait();
            return;
        }

        for (IssueRecord d:a){
            if (d.getTitle().equals(titleTF.getText()) && d.getAuthor().equals(authorTF.getText()) && contactNumberTF.getText().equals(d.getContactNumber()) && d.getIssueStatus().equals("Issued")){
                d.setReturnDate(LocalDate.now());
                d.setIssueStatus("Returned");
                if (d.getDueDate().isBefore(LocalDate.now())) {
                    Alert a = new Alert(Alert.AlertType.ERROR);
                    a.setContentText("Book returned late. Fine: 100 Taka");
                    a.showAndWait();
                }
                break;
            }
        }

        File p=new File("IssueRecord.bin");
        FileOutputStream fos;
        ObjectOutputStream oos=null;
        try {
            fos = new FileOutputStream(p);
            oos = new ObjectOutputStream(fos);

            processBookReturnTV.getItems().clear();
            for (IssueRecord n:a){
                oos.writeObject(n);
                processBookReturnTV.getItems().add(n);
            }
            oos.close();

        } catch (Exception e) {
            if(oos!=null) {
                try {
                    oos.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }



        File f=new File("Book.bin");
        FileOutputStream fosI;
        ObjectOutputStream oosI=null;
        try {
            fosI = new FileOutputStream(f, false);
            oosI = new ObjectOutputStream(fosI);

            for (Book x:z){
                oosI.writeObject(x);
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