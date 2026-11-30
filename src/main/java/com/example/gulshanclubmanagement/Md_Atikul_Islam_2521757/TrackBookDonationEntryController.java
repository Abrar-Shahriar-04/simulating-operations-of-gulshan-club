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

public class TrackBookDonationEntryController
{
    @javafx.fxml.FXML
    private TableColumn<DonationRecord, String> donorNameTC;
    @javafx.fxml.FXML
    private TextField numberOfCopiesTF;
    @javafx.fxml.FXML
    private TableColumn<DonationRecord, String> categoryTC;
    @javafx.fxml.FXML
    private TableColumn<DonationRecord, LocalDate> dateTC;
    @javafx.fxml.FXML
    private TableColumn<DonationRecord, String> authorTC;
    @javafx.fxml.FXML
    private TableView<DonationRecord> donorTV;
    @javafx.fxml.FXML
    private TableColumn<DonationRecord, String> titleTC;
    @javafx.fxml.FXML
    private TextField authorTF;
    @javafx.fxml.FXML
    private ComboBox<String> categoryCB;
    @javafx.fxml.FXML
    private AnchorPane mainPane;
    @javafx.fxml.FXML
    private TableColumn<DonationRecord, Integer> copiesTC;
    @javafx.fxml.FXML
    private TextField titleTF;


    ArrayList<DonationRecord> a=new ArrayList<>();
    @javafx.fxml.FXML
    private TextField donorNameTF;

    @javafx.fxml.FXML
    public void initialize() {
        donorNameTC.setCellValueFactory(new PropertyValueFactory<>("donorName"));
        titleTC.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorTC.setCellValueFactory(new PropertyValueFactory<>("author"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        copiesTC.setCellValueFactory(new PropertyValueFactory<>("copies"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));


        categoryCB.getItems().addAll("Fiction", "Non-Fiction", "Science/Tech", "History", "Biography", "Religion", "Children");


        File f=new File("DonationRecord.bin");
        FileInputStream fis;
        ObjectInputStream ois=null;
        try{
            fis=new FileInputStream(f);
            ois=new ObjectInputStream(fis);
            if (f.exists()){
                DonationRecord v;
                while(true) {
                    try{
                        v = (DonationRecord) ois.readObject();
                        donorTV.getItems().add(v);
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
    public void saveDonationButtonOA(ActionEvent actionEvent) {
        if (donorNameTF.getText().isEmpty() || authorTF.getText().isEmpty() || numberOfCopiesTF.getText().isEmpty() || categoryCB.getValue().isEmpty()){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Required fields can not be empty");
            a.showAndWait();
            return;
        }

        if (authorTF.getText().length()<2 && titleTF.getText().length()<2){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Title and author must contain at least 2 characters");
            a.showAndWait();
            return;
        }

        int n;

        try{
            n=Integer.parseInt(numberOfCopiesTF.getText());
        }
        catch (Exception e){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Number of damaged copies can not be text");
            a.showAndWait();
            return;
        }

        if (n<=0){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("Number of damaged copies must be greater than 0");
            a.showAndWait();
            return;
        }

        for (DonationRecord u:a){
            if (u.getAuthor().equals(authorTF.getText()) && u.getTitle().equals(titleTF.getText()) && u.getDonorName().equals(donorNameTF.getText()) && u.getDate().isEqual(LocalDate.now())){
                Alert a=new Alert(Alert.AlertType.ERROR);
                a.setContentText("This donation is already recorded");
                a.showAndWait();
                return;
            }
        }

        //DonationRecord(String title, String author, String donorName, String category, int copies, LocalDate date)

        DonationRecord c =new DonationRecord(titleTF.getText(), authorTF.getText(), donorNameTF.getText(), categoryCB.getValue(), n, LocalDate.now());

        donorTV.getItems().add(c);

        File p=new File("DonationRecord.bin");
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
            a.setContentText("Donation recorded successfully.");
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
}