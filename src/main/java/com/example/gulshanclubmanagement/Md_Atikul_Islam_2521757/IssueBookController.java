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

public class IssueBookController
{
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, LocalDate> dueDateTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, LocalDate> returnDateTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, LocalDate> issueDateTC;
    @javafx.fxml.FXML
    private TableView<IssueRecord> issueTV;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, String> authorTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, String> issueStatusTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, Integer> renewCountTC;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, String > titleTC;
    @javafx.fxml.FXML
    private TextField authorTF;
    @javafx.fxml.FXML
    private AnchorPane mainPane;
    @javafx.fxml.FXML
    private TableColumn<IssueRecord, String> contactNoTC;
    @javafx.fxml.FXML
    private TextField titleTF;
    @javafx.fxml.FXML
    private TextField contactNoTF;

    ArrayList<IssueRecord> a=new ArrayList<>();
    ArrayList<Book> y=new ArrayList<>();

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
                        issueTV.getItems().add(v);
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



        File b=new File("Book.bin");
        FileInputStream fiss;
        ObjectInputStream oiss=null;
        try{
            fiss=new FileInputStream(b);
            oiss=new ObjectInputStream(fiss);
            if (b.exists()){
                Book va;
                while(true) {
                    try{
                        va = (Book) oiss.readObject();
                        y.add(va);
                    }
                    catch(Exception e){
                        break;
                    }
                }
            }
        }

        catch (Exception e){
            if(oiss!=null) {
                try {
                    oiss.close();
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
    public void issueBookButtonOA(ActionEvent actionEvent) {
        if (titleTF.getText().isEmpty() || authorTF.getText().isEmpty() || contactNoTF.getText().isEmpty()){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill the required fields");
            a.showAndWait();
            return;
        }

        boolean check=false;
        for (Book d:y){
            if (d.getTitle().equals(titleTF.getText()) && d.getAuthor().equals(authorTF.getText())){
                check=true;
            }
        }

        if (check==false){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("The book is not in the Inventory");
            a.showAndWait();
            return;
        }

        int count=0;
        for (IssueRecord l:a){
            if (l.getContactNumber().equals(contactNoTF.getText()) && l.getIssueStatus().equals("Issued")){
                count+=1;
            }
        }

        if (count>=3){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Member has already borrowed 3 books");
            a.showAndWait();
            return;
        }


        //IssueRecord(String contactNumber, String title, String author, LocalDate issueDate, LocalDate dueDate, LocalDate returnDate, String issueStatus, int renewCount)

        IssueRecord c=new IssueRecord(contactNoTF.getText(), titleTF.getText(), authorTF.getText(), LocalDate.now(), LocalDate.now().plusDays(14), null, "Issued", 0);

        File p=new File("IssueRecord.bin");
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
            a.add(c);
            issueTV.getItems().clear();
            for (IssueRecord u:a){
                issueTV.getItems().add(u);
            }

        } catch (Exception e) {
            if(oos!=null) {
                try {
                    oos.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }


        for (Book h:y){
            if (h.getTitle().equals(titleTF.getText()) && h.getAuthor().equals(authorTF.getText())){
                h.setAvailableCopies(h.getAvailableCopies()-1);
            }
        }

        File f=new File("Book.bin");
        FileOutputStream fosI;
        ObjectOutputStream oosI=null;
        try {
            fosI = new FileOutputStream(f, false);
            oosI = new ObjectOutputStream(fosI);

            for (Book x:y){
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