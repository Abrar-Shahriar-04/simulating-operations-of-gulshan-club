package com.gulshanclub.controller;

import com.gulshanclub.model.MealRecord;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.DatePicker;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

/** Kitchen Manager, Goal-6: Daily Meal Summary Chart. */
public class MealChartController extends BaseController {
    @FXML private DatePicker datePicker;
    @FXML private BarChart<String, Number> mealChart;

    @FXML
    private void handleShowChart() {
        LocalDate date = datePicker.getValue();
        if (date == null) {
            showError("Please Select a date");
            return;
        }
        Map<String, Integer> totals = new LinkedHashMap<>();
        for (MealRecord m : MealRecord.loadAll()) {
            if (m.getDate().equals(date.toString())) totals.merge(m.getCategory(), m.getCount(), Integer::sum);
        }
        mealChart.getData().clear();
        if (totals.isEmpty()) {
            showInfo("No meal data available for this date");
            return;
        }
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Items prepared on " + date);
        totals.forEach((category, total) -> series.getData().add(new XYChart.Data<>(category, total)));
        mealChart.getData().add(series);
    }
}
