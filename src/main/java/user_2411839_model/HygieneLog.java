package user_2411839_model;

import java.io.Serializable;
import java.util.List;

public class HygieneLog implements Serializable {
    private static final long serialVersionUID = 1L;

    private String logDate;
    private String completedTasks;

    public HygieneLog(String logDate, String completedTasks) {
        this.logDate = logDate;
        this.completedTasks = completedTasks;
    }

    public String getLogDate() {
        return logDate;
    }

    public String getCompletedTasks() {
        return completedTasks;
    }

    public void setLogDate(String logDate) {
        this.logDate = logDate;
    }

    public void setCompletedTasks(String completedTasks) {
        this.completedTasks = completedTasks;
    }

    @Override
    public String toString() {
        return "HygieneLog{" +
                "logDate=" + logDate +
                ", completedTasks=" + completedTasks +
                '}';
    }
}
