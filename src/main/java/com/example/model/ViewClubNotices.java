package com.example.imtiaz_2520903.model;

import java.io.Serializable;
import java.time.LocalDate;

public class ViewClubNotices implements Serializable {
    private String NoticeTitle;
    private String Category;
    private LocalDate PublishDate;
    private boolean Important;
    private String NoticeDetails;

    public ViewClubNotices(String noticeTitle, String category, LocalDate publishDate, boolean important, String noticeDetails) {
        NoticeTitle = noticeTitle;
        Category = category;
        PublishDate = publishDate;
        Important = important;
        NoticeDetails = noticeDetails;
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

    public LocalDate getPublishDate() {
        return PublishDate;
    }

    public void setPublishDate(LocalDate publishDate) {
        PublishDate = publishDate;
    }

    public boolean isImportant() {
        return Important;
    }

    public void setImportant(boolean important) {
        Important = important;
    }

    public String getNoticeDetails() {
        return NoticeDetails;
    }

    public void setNoticeDetails(String noticeDetails) {
        NoticeDetails = noticeDetails;
    }

    @Override
    public String toString() {
        return "ViewClubNotices{" + "NoticeTitle=" + NoticeTitle + ", " + "Category=" + Category + ", " + "PublishDate=" + PublishDate + ", " + "Important=" + Important + ", " + "NoticeDetails=" + NoticeDetails + "}";
    }
}
