package model;

import java.sql.Timestamp;
import java.util.List;

/** Mot don hang dat mon cua khach hang. */
public class Order {
    private int id;
    private int userId;
    private String userName;
    private String note;
    private double total;
    private String status;
    private Timestamp createdAt;
    private List<OrderItem> items;

    public Order() {
    }

    public Order(int id, int userId, String userName, String note, double total, String status, Timestamp createdAt) {
        this.id = id;
        this.userId = userId;
        this.userName = userName;
        this.note = note;
        this.total = total;
        this.status = status;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getNote() {
        return note;
    }

    public double getTotal() {
        return total;
    }

    public String getStatus() {
        return status;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    /** Tong so mon trong don (cong so luong tung dong). */
    public int getItemCount() {
        int count = 0;
        if (items != null) {
            for (OrderItem item : items) {
                count += item.getQuantity();
            }
        }
        return count;
    }
}
