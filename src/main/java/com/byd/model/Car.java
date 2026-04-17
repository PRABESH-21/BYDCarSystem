package com.byd.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Car - Model representing a BYD vehicle in the system.
 * Maps to the `cars` table in the database.
 */
public class Car {

    private int        carId;
    private String     modelName;
    private String     category;       // sedan, suv, hatchback, mpv, sports
    private int        year;
    private String     color;
    private BigDecimal priceBuy;
    private BigDecimal priceRentPerDay;
    private String     mileage;
    private int        rangeKm;
    private BigDecimal batteryKwh;
    private int        seats;
    private String     description;
    private String     imageUrl;
    private boolean    availableBuy;
    private boolean    availableRent;
    private int        stockQty;
    private Timestamp  createdAt;

    public Car() {}

    // --- Getters and Setters ---

    public int getCarId()                       { return carId; }
    public void setCarId(int carId)             { this.carId = carId; }

    public String getModelName()                { return modelName; }
    public void setModelName(String modelName)  { this.modelName = modelName; }

    public String getCategory()                 { return category; }
    public void setCategory(String category)    { this.category = category; }

    public int getYear()                        { return year; }
    public void setYear(int year)               { this.year = year; }

    public String getColor()                    { return color; }
    public void setColor(String color)          { this.color = color; }

    public BigDecimal getPriceBuy()                     { return priceBuy; }
    public void setPriceBuy(BigDecimal priceBuy)        { this.priceBuy = priceBuy; }

    public BigDecimal getPriceRentPerDay()                      { return priceRentPerDay; }
    public void setPriceRentPerDay(BigDecimal priceRentPerDay)  { this.priceRentPerDay = priceRentPerDay; }

    public String getMileage()                  { return mileage; }
    public void setMileage(String mileage)      { this.mileage = mileage; }

    public int getRangeKm()                     { return rangeKm; }
    public void setRangeKm(int rangeKm)         { this.rangeKm = rangeKm; }

    public BigDecimal getBatteryKwh()                   { return batteryKwh; }
    public void setBatteryKwh(BigDecimal batteryKwh)    { this.batteryKwh = batteryKwh; }

    public int getSeats()                       { return seats; }
    public void setSeats(int seats)             { this.seats = seats; }

    public String getDescription()                      { return description; }
    public void setDescription(String description)      { this.description = description; }

    public String getImageUrl()                         { return imageUrl; }
    public void setImageUrl(String imageUrl)            { this.imageUrl = imageUrl; }

    public boolean isAvailableBuy()                     { return availableBuy; }
    public void setAvailableBuy(boolean availableBuy)   { this.availableBuy = availableBuy; }

    public boolean isAvailableRent()                    { return availableRent; }
    public void setAvailableRent(boolean availableRent) { this.availableRent = availableRent; }

    public int getStockQty()                    { return stockQty; }
    public void setStockQty(int stockQty)       { this.stockQty = stockQty; }

    public Timestamp getCreatedAt()                     { return createdAt; }
    public void setCreatedAt(Timestamp createdAt)       { this.createdAt = createdAt; }

    /** Returns category with first letter capitalised. */
    public String getCategoryDisplay() {
        if (category == null || category.isEmpty()) return "";
        return category.substring(0, 1).toUpperCase() + category.substring(1);
    }

    @Override
    public String toString() {
        return "Car{carId=" + carId + ", modelName='" + modelName + "', category='" + category + "'}";
    }
}
