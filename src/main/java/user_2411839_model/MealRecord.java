package user_2411839_model;

import java.io.Serializable;
import java.util.List;

public class MealRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String mealDate;
    private String category;
    private int itemsPrepared;

    public MealRecord(String mealDate, String category, int itemsPrepared) {
        this.mealDate = mealDate;
        this.category = category;
        this.itemsPrepared = itemsPrepared;
    }

    public String getMealDate() {
        return mealDate;
    }

    public String getCategory() {
        return category;
    }

    public int getItemsPrepared() {
        return itemsPrepared;
    }

    public void setMealDate(String mealDate) {
        this.mealDate = mealDate;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setItemsPrepared(int itemsPrepared) {
        this.itemsPrepared = itemsPrepared;
    }

    @Override
    public String toString() {
        return "MealRecord{" +
                "mealDate=" + mealDate +
                ", category=" + category +
                ", itemsPrepared=" + itemsPrepared +
                '}';
    }
}
