package com.example.gulshanclubmanagement.Md_Atikul_Islam_2521757;

import java.io.Serializable;
import java.time.LocalDate;

public class IssueRecord implements Serializable {
    private String contactNumber;
    private String title;
    private String author;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String issueStatus;
    private int renewCount;


    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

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

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public String getIssueStatus() {
        return issueStatus;
    }

    public void setIssueStatus(String issueStatus) {
        this.issueStatus = issueStatus;
    }

    public int getRenewCount() {
        return renewCount;
    }

    public void setRenewCount(int renewCount) {
        this.renewCount = renewCount;
    }


    public IssueRecord(String contactNumber, String title, String author, LocalDate issueDate, LocalDate dueDate, LocalDate returnDate, String issueStatus, int renewCount) {
        this.contactNumber = contactNumber;
        this.title = title;
        this.author = author;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.issueStatus = issueStatus;
        this.renewCount = renewCount;
    }


    @Override
    public String toString() {
        return "IssueRecord{" +
                "contactNumber='" + contactNumber + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", issueDate=" + issueDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", issueStatus='" + issueStatus + '\'' +
                ", renewCount=" + renewCount +
                '}';
    }
}
