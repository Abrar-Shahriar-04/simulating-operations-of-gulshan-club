package user_2411839_model;

import java.io.Serializable;
import java.util.List;

public class StockItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String itemId;
    private String itemName;
    private String category;
    private double quantity;
    private String unit;

    public StockItem(String itemId, String itemName, String category, double quantity, String unit) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.quantity = quantity;
        this.unit = unit;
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

    public double getQuantity() {
        return quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    @Override
    public String toString() {
        return "StockItem{" +
                "itemId=" + itemId +
                ", itemName=" + itemName +
                ", category=" + category +
                ", quantity=" + quantity +
                ", unit=" + unit +
                '}';
    }
}
