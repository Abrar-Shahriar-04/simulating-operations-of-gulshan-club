package com.example.imtiaz_2520903.controller;


import com.example.imtiaz_2520903.commonclass.AppendableObjectOutputStream;
import com.example.imtiaz_2520903.model.PublishClubNotice;
import com.example.imtiaz_2520903.commonclass.SceneSwitcher;
import com.example.imtiaz_2520903.commonclass.AlertUntil;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

import java.time.LocalDate;
import java.util.ArrayList;

public class PublishClubNoticeViewController
{
    @javafx.fxml.FXML
    private TextField TFNoticeTitle;
    @javafx.fxml.FXML
    private ComboBox<String> ComboBoxNoticeCategory;
    @javafx.fxml.FXML
    private TextArea TANoticeDetails;
    @javafx.fxml.FXML
    private DatePicker DatePickerPublishDate;
    @javafx.fxml.FXML
    private DatePicker DatePickerExpiryDate;
    @javafx.fxml.FXML
    private CheckBox CheckBoxImportant;
    @javafx.fxml.FXML
    private TableView<PublishClubNotice> TableViewData;
    @javafx.fxml.FXML
    private TableColumn<PublishClubNotice, String> ColNoticeTitle;
    @javafx.fxml.FXML
    private TableColumn<PublishClubNotice, LocalDate> ColPublishDate;
    @javafx.fxml.FXML
    private TableColumn<PublishClubNotice, String> ColNoticeStatus;
    @javafx.fxml.FXML
    private Label LabelShowMassage;

    @javafx.fxml.FXML
    public void initialize() {
        ComboBoxNoticeCategory.getItems().addAll("General", "Event", "Facility", "Urgent");
        ColNoticeTitle.setCellValueFactory(new PropertyValueFactory<>("NoticeTitle"));
        ColPublishDate.setCellValueFactory(new PropertyValueFactory<>("PublishDate"));
        ColNoticeStatus.setCellValueFactory(new PropertyValueFactory<>("Status"));
    }

    @javafx.fxml.FXML
    public void handlePublishNotice(ActionEvent actionEvent) {

        String title = TFNoticeTitle.getText();
        String category = ComboBoxNoticeCategory.getValue();
        String details = TANoticeDetails.getText();
        LocalDate publishDate = DatePickerPublishDate.getValue();
        LocalDate expiryDate = DatePickerExpiryDate.getValue();

        if (title.isEmpty() || details.isEmpty() || category == null || publishDate == null || expiryDate == null) {

            AlertUntil.errorAlert("Please fill up all fields!");
            return;
        }
        if (expiryDate.isBefore(publishDate)) {

            AlertUntil.errorAlert("Expiry date cannot be before publish date!");

            return; }
        String status;
        if (expiryDate.isBefore(LocalDate.now())) {
            status = "Expired";

        }
        else {
            status = "Published";
        }

        String NoticeID = "N" + (System.currentTimeMillis() % 100000);

        PublishClubNotice notice = new PublishClubNotice(
                NoticeID,
                title,
                category,
                details,
                publishDate,
                expiryDate,
                CheckBoxImportant.isSelected(),
                status
        );

        File f = new File("Club Notices.bin");

        try { FileOutputStream fos; ObjectOutputStream oos;
            if (f.exists()) {

                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            } oos.writeObject(notice);
            oos.close();
            TableViewData.getItems().add(notice);
            LabelShowMassage.setText("Notice published successfully!");
        }
        catch (Exception e) {
            AlertUntil.errorAlert("File is not save!");
            e.printStackTrace(); }
    }

    @javafx.fxml.FXML
    public void handleUpdateSelectedNotice(ActionEvent actionEvent) {

        PublishClubNotice selected = TableViewData.getSelectionModel().getSelectedItem();

        if (selected == null) {
            TableViewData.getItems().clear();

            File savedFile = new File("Club Notices.bin");

            if (savedFile.exists()) {

                try {
                    ObjectInputStream read = new ObjectInputStream(new FileInputStream(savedFile));

                    while (true) {
                        try {
                            TableViewData.getItems().add((PublishClubNotice) read.readObject());

                        }
                        catch (EOFException e) {

                            break;
                        }
                    } read.close();

                }
                catch (Exception e) {

                    AlertUntil.errorAlert("Could not load notice records!");

                    e.printStackTrace();
                    return;
                }
            }

            AlertUntil.infoAlert("Notice records loaded. Select one notice and click Update again.");

            return;
        }
        if (TFNoticeTitle.getText().isEmpty() || ComboBoxNoticeCategory.getValue() == null || TANoticeDetails.getText().isEmpty() || DatePickerPublishDate.getValue() == null || DatePickerExpiryDate.getValue() == null) {

            AlertUntil.errorAlert("Please fill up all fields!");

            return;
        }
        try {

            File f = new File("Club Notices.bin");

          ArrayList<PublishClubNotice> list = new ArrayList<>();

          ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));

          while (true) {

              try { list.add((PublishClubNotice) ois.readObject());
              }
              catch (EOFException e) {
                  break;

              }
          }
          ois.close();

          for (PublishClubNotice n : list)

              if (n.getNoticeID().equals(selected.getNoticeID())) {

                  n.setNoticeTitle(TFNoticeTitle.getText());
                  n.setCategory(ComboBoxNoticeCategory.getValue());
                  n.setNoticeDetails(TANoticeDetails.getText());
                  n.setPublishDate(DatePickerPublishDate.getValue());
                  n.setExpiryDate(DatePickerExpiryDate.getValue());
                  n.setImportant(CheckBoxImportant.isSelected());
                  n.setStatus("Published");
              }
          ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));

          for (PublishClubNotice n : list)

              oos.writeObject(n);
          oos.close();
          TableViewData.getItems().setAll(list);
          LabelShowMassage.setText("Notice updated successfully!");
        }
        catch (Exception e) {
            AlertUntil.errorAlert("Could not update notice!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleDeleteSelectedNotice(ActionEvent actionEvent) {

        PublishClubNotice selected = TableViewData.getSelectionModel().getSelectedItem();

        if (selected == null) {
            TableViewData.getItems().clear();

            File savedFile = new File("Club Notices.bin");

            if (savedFile.exists()) {

                try {

                    ObjectInputStream read = new ObjectInputStream(new FileInputStream(savedFile));

                    while (true) {

                        try {

                            TableViewData.getItems().add((PublishClubNotice) read.readObject());

                        }
                        catch (EOFException e)
                        {
                            break;
                        }
                    }
                    read.close();
                }
                catch
                (Exception e) {

                    AlertUntil.errorAlert("Could not load notice records!");
                    e.printStackTrace();
                    return;
                }
            }
            AlertUntil.infoAlert("Notice records loaded. Select one notice and click Delete again.");
            return; }
        try {

            File f = new File("Club Notices.bin");

            ArrayList<PublishClubNotice> list = new ArrayList<>();

            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));

            while (true) {

                try {
                    PublishClubNotice n = (PublishClubNotice) ois.readObject();

                    if (!n.getNoticeID().equals(selected.getNoticeID())) list.add(n);
                }
                catch
                (EOFException e) {
                    break;
                }
            }
            ois.close();
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));

            for (PublishClubNotice n : list)
                oos.writeObject(n);
            oos.close();
            TableViewData.getItems().setAll(list);
            LabelShowMassage.setText("Notice deleted successfully!");
        } catch (Exception e) {
            AlertUntil.errorAlert("Could not delete notice!");
            e.printStackTrace(); }
    }


    @javafx.fxml.FXML
    public void handleClearAllInputField(ActionEvent actionEvent) {
        TFNoticeTitle.clear();
        ComboBoxNoticeCategory.setValue(null);
        TANoticeDetails.clear();
        DatePickerPublishDate.setValue(null);
        DatePickerExpiryDate.setValue(null);
        CheckBoxImportant.setSelected(false);
        TableViewData.getSelectionModel().clearSelection();
        LabelShowMassage.setText("All fields cleared!");
    }


    @javafx.fxml.FXML
    public void handleBackToClubPresidentDashBoard(ActionEvent actionEvent) {
            SceneSwitcher.switchScene(actionEvent, "ClubPresidentDashboardView.fxml", "Club President Dashboard");}


}
