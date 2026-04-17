package com.byd.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * PurchaseOrder - Model for car purchase transactions.
 * Maps to the `purchase_orders` table.
 */
public class PurchaseOrder {

    private int        orderId;
    private int        userId;
    private int        carId;
    private Timestamp  orderDate;
    private String     status;         // pending, confirmed, cancelled
    private BigDecimal totalAmount;
    private String     paymentMethod;
    private String     notes;

    // Joined fields for display (not stored in this table)
    private String     carModelName;
    private String     userFullName;
    private String     userEmail;

    public PurchaseOrder() {}

    // --- Getters and Setters ---

    public int getOrderId()                     { return orderId; }
    public void setOrderId(int orderId)         { this.orderId = orderId; }

    public int getUserId()                      { return userId; }
    public void setUserId(int userId)           { this.userId = userId; }

    public int getCarId()                       { return carId; }
    public void setCarId(int carId)             { this.carId = carId; }

    public Timestamp getOrderDate()                     { return orderDate; }
    public void setOrderDate(Timestamp orderDate)       { this.orderDate = orderDate; }

    public String getStatus()                   { return status; }
    public void setStatus(String status)        { this.status = status; }

    public BigDecimal getTotalAmount()                  { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount)  { this.totalAmount = totalAmount; }

    public String getPaymentMethod()                    { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod)  { this.paymentMethod = paymentMethod; }

    public String getNotes()                    { return notes; }
    public void setNotes(String notes)          { this.notes = notes; }

    public String getCarModelName()                     { return carModelName; }
    public void setCarModelName(String carModelName)    { this.carModelName = carModelName; }

    public String getUserFullName()                     { return userFullName; }
    public void setUserFullName(String userFullName)    { this.userFullName = userFullName; }

    public String getUserEmail()                { return userEmail; }
    public void setUserEmail(String userEmail)  { this.userEmail = userEmail; }

    @Override
    public String toString() {
        return "PurchaseOrder{orderId=" + orderId + ", carId=" + carId + ", status='" + status + "'}";
    }
}
