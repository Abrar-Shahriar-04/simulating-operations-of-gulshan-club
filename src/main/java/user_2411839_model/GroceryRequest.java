package user_2411839_model;

import java.io.Serializable;
import java.util.List;

public class GroceryRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    private String itemName;
    private double quantity;
    private String unit;
    private String requestDate;

    public GroceryRequest(String itemName, double quantity, String unit, String requestDate) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.unit = unit;
        this.requestDate = requestDate;
    }

    public String getItemName() {
        return itemName;
    }

    public double getQuantity() {
        return quantity;
    }

    public String getUnit() {
        return unit;
    }

    public String getRequestDate() {
        return requestDate;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setRequestDate(String requestDate) {
        this.requestDate = requestDate;
    }

    @Override
    public String toString() {
        return "GroceryRequest{" +
                "itemName=" + itemName +
                ", quantity=" + quantity +
                ", unit=" + unit +
                ", requestDate=" + requestDate +
                '}';
    }
}
