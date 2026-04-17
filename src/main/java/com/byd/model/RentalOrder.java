package com.byd.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * RentalOrder - Model for car rental transactions.
 * Maps to the `rental_orders` table.
 */
public class RentalOrder {

    private int        rentalId;
    private int        userId;
    private int        carId;
    private Date       startDate;
    private Date       endDate;
    private int        totalDays;
    private BigDecimal totalAmount;
    private String     status;         // pending, active, completed, cancelled
    private Timestamp  createdAt;

    // Joined fields for display
    private String     carModelName;
    private String     userFullName;
    private String     userEmail;
    private BigDecimal pricePerDay;

    public RentalOrder() {}

    // --- Getters and Setters ---

    public int getRentalId()                    { return rentalId; }
    public void setRentalId(int rentalId)       { this.rentalId = rentalId; }

    public int getUserId()                      { return userId; }
    public void setUserId(int userId)           { this.userId = userId; }

    public int getCarId()                       { return carId; }
    public void setCarId(int carId)             { this.carId = carId; }

    public Date getStartDate()                  { return startDate; }
    public void setStartDate(Date startDate)    { this.startDate = startDate; }

    public Date getEndDate()                    { return endDate; }
    public void setEndDate(Date endDate)        { this.endDate = endDate; }

    public int getTotalDays()                   { return totalDays; }
    public void setTotalDays(int totalDays)     { this.totalDays = totalDays; }

    public BigDecimal getTotalAmount()                  { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount)  { this.totalAmount = totalAmount; }

    public String getStatus()                   { return status; }
    public void setStatus(String status)        { this.status = status; }

    public Timestamp getCreatedAt()                     { return createdAt; }
    public void setCreatedAt(Timestamp createdAt)       { this.createdAt = createdAt; }

    public String getCarModelName()                     { return carModelName; }
    public void setCarModelName(String carModelName)    { this.carModelName = carModelName; }

    public String getUserFullName()                     { return userFullName; }
    public void setUserFullName(String userFullName)    { this.userFullName = userFullName; }

    public String getUserEmail()                { return userEmail; }
    public void setUserEmail(String userEmail)  { this.userEmail = userEmail; }

    public BigDecimal getPricePerDay()                  { return pricePerDay; }
    public void setPricePerDay(BigDecimal pricePerDay)  { this.pricePerDay = pricePerDay; }

    @Override
    public String toString() {
        return "RentalOrder{rentalId=" + rentalId + ", carId=" + carId + ", status='" + status + "'}";
    }
}
