package user_2411839_model;

import java.io.Serializable;
import java.util.List;

public class FoodItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String itemId;
    private String itemName;
    private String category;
    private double price;
    private boolean available;
    private boolean special;
    private double specialPrice;

    public FoodItem(String itemId, String itemName, String category, double price, boolean available, boolean special, double specialPrice) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.price = price;
        this.available = available;
        this.special = special;
        this.specialPrice = specialPrice;
    }

    public String getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public boolean isSpecial() {
        return special;
    }

    public double getSpecialPrice() {
        return specialPrice;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setSpecial(boolean special) {
        this.special = special;
    }

    public void setSpecialPrice(double specialPrice) {
        this.specialPrice = specialPrice;
    }

    @Override
    public String toString() {
        return "FoodItem{" +
                "itemId=" + itemId +
                ", itemName=" + itemName +
                ", category=" + category +
                ", price=" + price +
                ", available=" + available +
                ", special=" + special +
                ", specialPrice=" + specialPrice +
                '}';
    }
}
