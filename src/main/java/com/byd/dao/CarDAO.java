package com.byd.dao;

import com.byd.model.Car;
import com.byd.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * CarDAO - Data Access Object for Car CRUD operations.
 * Handles all database interactions for the cars table.
 */
public class CarDAO {

    /** Returns all cars for general browsing. */
    public List<Car> findAll() throws SQLException {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars ORDER BY created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) cars.add(mapRow(rs));
        }
        return cars;
    }

    /** Returns all cars available for buying. */
    public List<Car> findAvailableForBuy() throws SQLException {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars WHERE available_buy=TRUE AND stock_qty>0 ORDER BY price_buy ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) cars.add(mapRow(rs));
        }
        return cars;
    }

    /** Returns all cars available for renting. */
    public List<Car> findAvailableForRent() throws SQLException {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars WHERE available_rent=TRUE ORDER BY price_rent_per_day ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) cars.add(mapRow(rs));
        }
        return cars;
    }

    /** Returns cars filtered by category. */
    public List<Car> findByCategory(String category) throws SQLException {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars WHERE category=? ORDER BY price_buy ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, category);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) cars.add(mapRow(rs));
            }
        }
        return cars;
    }

    /** Finds a single car by ID. */
    public Car findById(int carId) throws SQLException {
        String sql = "SELECT * FROM cars WHERE car_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, carId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    /** Inserts a new car (admin). */
    public boolean createCar(Car car) throws SQLException {
        String sql = "INSERT INTO cars (model_name, category, year, color, price_buy, price_rent_per_day, " +
                     "mileage, range_km, battery_kwh, seats, description, image_url, available_buy, available_rent, stock_qty) " +
                     "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1,  car.getModelName());
            ps.setString(2,  car.getCategory());
            ps.setInt(3,     car.getYear());
            ps.setString(4,  car.getColor());
            ps.setBigDecimal(5,  car.getPriceBuy());
            ps.setBigDecimal(6,  car.getPriceRentPerDay());
            ps.setString(7,  car.getMileage());
            ps.setInt(8,     car.getRangeKm());
            ps.setBigDecimal(9,  car.getBatteryKwh());
            ps.setInt(10,    car.getSeats());
            ps.setString(11, car.getDescription());
            ps.setString(12, car.getImageUrl());
            ps.setBoolean(13, car.isAvailableBuy());
            ps.setBoolean(14, car.isAvailableRent());
            ps.setInt(15,    car.getStockQty());
            return ps.executeUpdate() > 0;
        }
    }

    /** Updates an existing car (admin). */
    public boolean updateCar(Car car) throws SQLException {
        String sql = "UPDATE cars SET model_name=?, category=?, year=?, color=?, price_buy=?, " +
                     "price_rent_per_day=?, range_km=?, battery_kwh=?, seats=?, description=?, " +
                     "image_url=?, available_buy=?, available_rent=?, stock_qty=? WHERE car_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1,  car.getModelName());
            ps.setString(2,  car.getCategory());
            ps.setInt(3,     car.getYear());
            ps.setString(4,  car.getColor());
            ps.setBigDecimal(5,  car.getPriceBuy());
            ps.setBigDecimal(6,  car.getPriceRentPerDay());
            ps.setInt(7,     car.getRangeKm());
            ps.setBigDecimal(8,  car.getBatteryKwh());
            ps.setInt(9,     car.getSeats());
            ps.setString(10, car.getDescription());
            ps.setString(11, car.getImageUrl());
            ps.setBoolean(12, car.isAvailableBuy());
            ps.setBoolean(13, car.isAvailableRent());
            ps.setInt(14,    car.getStockQty());
            ps.setInt(15,    car.getCarId());
            return ps.executeUpdate() > 0;
        }
    }

    /** Deletes a car by ID (admin). */
    public boolean deleteCar(int carId) throws SQLException {
        String sql = "DELETE FROM cars WHERE car_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, carId);
            return ps.executeUpdate() > 0;
        }
    }

    /** Decrements stock after a purchase. */
    public boolean decrementStock(int carId) throws SQLException {
        String sql = "UPDATE cars SET stock_qty = stock_qty - 1, " +
                     "available_buy = (stock_qty - 1 > 0) WHERE car_id=? AND stock_qty > 0";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, carId);
            return ps.executeUpdate() > 0;
        }
    }

    /** Maps a ResultSet row to a Car object. */
    private Car mapRow(ResultSet rs) throws SQLException {
        Car c = new Car();
        c.setCarId(rs.getInt("car_id"));
        c.setModelName(rs.getString("model_name"));
        c.setCategory(rs.getString("category"));
        c.setYear(rs.getInt("year"));
        c.setColor(rs.getString("color"));
        c.setPriceBuy(rs.getBigDecimal("price_buy"));
        c.setPriceRentPerDay(rs.getBigDecimal("price_rent_per_day"));
        c.setMileage(rs.getString("mileage"));
        c.setRangeKm(rs.getInt("range_km"));
        c.setBatteryKwh(rs.getBigDecimal("battery_kwh"));
        c.setSeats(rs.getInt("seats"));
        c.setDescription(rs.getString("description"));
        c.setImageUrl(rs.getString("image_url"));
        c.setAvailableBuy(rs.getBoolean("available_buy"));
        c.setAvailableRent(rs.getBoolean("available_rent"));
        c.setStockQty(rs.getInt("stock_qty"));
        c.setCreatedAt(rs.getTimestamp("created_at"));
        return c;
    }
}
