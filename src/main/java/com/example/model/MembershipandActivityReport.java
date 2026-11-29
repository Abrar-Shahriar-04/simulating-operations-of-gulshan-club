package com.example.imtiaz_2520903.model;

import java.io.Serializable;
import java.time.LocalDate;

public class MembershipandActivityReport implements Serializable {
    private LocalDate StartDate;
    private LocalDate EndDate;
    private String ReportType;
    private String MetricCategory;
    private int CountValue;
    private String Details;

    public MembershipandActivityReport(LocalDate startDate, LocalDate endDate, String reportType, String metricCategory, int countValue, String details) {
        StartDate = startDate;
        EndDate = endDate;
        ReportType = reportType;
        MetricCategory = metricCategory;
        CountValue = countValue;
        Details = details;
    }

    public LocalDate getStartDate() {
        return StartDate;
    }

    public void setStartDate(LocalDate startDate) {
        StartDate = startDate;
    }

    public LocalDate getEndDate() {
        return EndDate;
    }

    public void setEndDate(LocalDate endDate) {
        EndDate = endDate;
    }

    public String getReportType() {
        return ReportType;
    }

    public void setReportType(String reportType) {
        ReportType = reportType;
    }

    public String getMetricCategory() {
        return MetricCategory;
    }

    public void setMetricCategory(String metricCategory) {
        MetricCategory = metricCategory;
    }

    public int getCountValue() {
        return CountValue;
    }

    public void setCountValue(int countValue) {
        CountValue = countValue;
    }

    public String getDetails() {
        return Details;
    }

    public void setDetails(String details) {
        Details = details;
    }

    @Override
    public String toString() {
        return "MembershipandActivityReport{" + "StartDate=" + StartDate + ", " + "EndDate=" + EndDate + ", " + "ReportType=" + ReportType + ", " + "MetricCategory=" + MetricCategory + ", " + "CountValue=" + CountValue + ", " + "Details=" + Details + "}";
    }
}
