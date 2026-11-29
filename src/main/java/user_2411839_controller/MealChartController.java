package user_2411839_controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import user_2411839_model.MealRecord;
import util.BinaryFileUtil;
import util.DataFiles;
import util.SceneSwitcher;
import util.StatusUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/** Kitchen Manager, Goal-6: Daily Meal Summary Chart. */
public class MealChartController {
    @FXML
    private DatePicker datePicker;
    @FXML
    private BarChart<String, Number> mealChart;
    @FXML
    private Label statusLabel;

    @FXML
    public void onShowChartClick(ActionEvent actionEvent) {
        LocalDate date = datePicker.getValue();
        if (date == null) {
            StatusUtil.error(statusLabel, "Please Select a date");
            return;
        }
        ArrayList<MealRecord> records = BinaryFileUtil.readList(DataFiles.MEALS);
        Map<String, Integer> totals = new LinkedHashMap<>();
        for (MealRecord m : records) {
            if (m.getMealDate().equals(date.toString())) {
                totals.merge(m.getCategory(), m.getItemsPrepared(), Integer::sum);
            }
        }
        mealChart.getData().clear();
        if (totals.isEmpty()) {
            StatusUtil.error(statusLabel, "No meal data available for this date");
            return;
        }
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Items prepared on " + date);
        for (Map.Entry<String, Integer> entry : totals.entrySet()) {
            series.getData().add(new XYChart.Data<String, Number>(entry.getKey(), entry.getValue()));
        }
        mealChart.getData().add(series);
        StatusUtil.success(statusLabel, "Chart shown for " + date);
    }

    @FXML
    public void onDashboardClick(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(
                actionEvent,
                "/user2411839/KitchenManager/kitchen-dashboard-view.fxml",
                "Kitchen Manager Dashboard");
    }
}
