package com.example.imtiaz_2520903.model;

import java.io.Serializable;
import java.time.LocalDate;

public class PublishClubNotice implements Serializable {
    private String NoticeID;
    private String NoticeTitle;
    private String Category;
    private String NoticeDetails;
    private LocalDate PublishDate;
    private LocalDate ExpiryDate;
    private boolean Important;
    private String Status;

    public PublishClubNotice(String noticeID, String noticeTitle, String category, String noticeDetails, LocalDate publishDate, LocalDate expiryDate, boolean important, String status) {
        NoticeID = noticeID;
        NoticeTitle = noticeTitle;
        Category = category;
        NoticeDetails = noticeDetails;
        PublishDate = publishDate;
        ExpiryDate = expiryDate;
        Important = important;
        Status = status;
    }

    public String getNoticeID() {
        return NoticeID;
    }

    public void setNoticeID(String noticeID) {
        NoticeID = noticeID;
    }

    public String getNoticeTitle() {
        return NoticeTitle;
    }

    public void setNoticeTitle(String noticeTitle) {
        NoticeTitle = noticeTitle;
    }

    public String getCategory() {
        return Category;
    }

    public void setCategory(String category) {
        Category = category;
    }

    public String getNoticeDetails() {
        return NoticeDetails;
    }

    public void setNoticeDetails(String noticeDetails) {
        NoticeDetails = noticeDetails;
    }

    public LocalDate getPublishDate() {
        return PublishDate;
    }

    public void setPublishDate(LocalDate publishDate) {
        PublishDate = publishDate;
    }

    public LocalDate getExpiryDate() {
        return ExpiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        ExpiryDate = expiryDate;
    }

    public boolean isImportant() {
        return Important;
    }

    public void setImportant(boolean important) {
        Important = important;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    @Override
    public String toString() {
        return "PublishClubNotice{" + "NoticeID=" + NoticeID + ", " + "NoticeTitle=" + NoticeTitle + ", " + "Category=" + Category + ", " + "NoticeDetails=" + NoticeDetails + ", " + "PublishDate=" + PublishDate + ", " + "ExpiryDate=" + ExpiryDate + ", " + "Important=" + Important + ", " + "Status=" + Status + "}";
    }
}
