package com.example.gulshanclubmanagement.Md_Atikul_Islam_2521757;

import java.io.Serializable;
import java.time.LocalDate;

public class DonationRecord implements Serializable {
    private String title;
    private String author;
    private String donorName;
    private String category;
    private int copies;
    private LocalDate date;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getCopies() {
        return copies;
    }

    public void setCopies(int copies) {
        this.copies = copies;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }


    public DonationRecord(String title, String author, String donorName, String category, int copies, LocalDate date) {
        this.title = title;
        this.author = author;
        this.donorName = donorName;
        this.category = category;
        this.copies = copies;
        this.date = date;
    }

    @Override
    public String toString() {
        return "DonationRecord{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", donorName='" + donorName + '\'' +
                ", category='" + category + '\'' +
                ", copies=" + copies +
                ", date=" + date +
                '}';
    }
}
