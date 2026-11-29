package user_2411839_model;

import java.io.Serializable;
import java.util.List;

public class KitchenOrder implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String orderId;
    private String tableNo;
    private String items;
    private String status;

    public KitchenOrder(String orderId, String tableNo, String items, String status) {
        this.orderId = orderId;
        this.tableNo = tableNo;
        this.items = items;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getTableNo() {
        return tableNo;
    }

    public String getItems() {
        return items;
    }

    public String getStatus() {
        return status;
    }

    public void setTableNo(String tableNo) {
        this.tableNo = tableNo;
    }

    public void setItems(String items) {
        this.items = items;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "KitchenOrder{" +
                "orderId=" + orderId +
                ", tableNo=" + tableNo +
                ", items=" + items +
                ", status=" + status +
                '}';
    }
}
