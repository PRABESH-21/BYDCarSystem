package com.byd.dao;

import com.byd.model.PurchaseOrder;
import com.byd.model.RentalOrder;
import com.byd.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * OrderDAO - Data Access Object for purchase and rental orders.
 * Handles CRUD operations on purchase_orders and rental_orders tables.
 */
public class OrderDAO {

    // ===================== PURCHASE ORDERS =====================

    /** Creates a new purchase order. */
    public boolean createPurchaseOrder(PurchaseOrder order) throws SQLException {
        String sql = "INSERT INTO purchase_orders (user_id, car_id, total_amount, payment_method, notes, status) " +
                     "VALUES (?, ?, ?, ?, ?, 'pending')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1,    order.getUserId());
            ps.setInt(2,    order.getCarId());
            ps.setBigDecimal(3, order.getTotalAmount());
            ps.setString(4, order.getPaymentMethod());
            ps.setString(5, order.getNotes());
            return ps.executeUpdate() > 0;
        }
    }

    /** Returns all purchase orders for a specific user. */
    public List<PurchaseOrder> findPurchaseOrdersByUser(int userId) throws SQLException {
        List<PurchaseOrder> orders = new ArrayList<>();
        String sql = "SELECT po.*, c.model_name FROM purchase_orders po " +
                     "JOIN cars c ON po.car_id = c.car_id " +
                     "WHERE po.user_id=? ORDER BY po.order_date DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PurchaseOrder o = mapPurchaseRow(rs);
                    o.setCarModelName(rs.getString("model_name"));
                    orders.add(o);
                }
            }
        }
        return orders;
    }

    /** Returns all purchase orders (admin). */
    public List<PurchaseOrder> findAllPurchaseOrders() throws SQLException {
        List<PurchaseOrder> orders = new ArrayList<>();
        String sql = "SELECT po.*, c.model_name, u.full_name, u.email FROM purchase_orders po " +
                     "JOIN cars c ON po.car_id = c.car_id " +
                     "JOIN users u ON po.user_id = u.user_id " +
                     "ORDER BY po.order_date DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                PurchaseOrder o = mapPurchaseRow(rs);
                o.setCarModelName(rs.getString("model_name"));
                o.setUserFullName(rs.getString("full_name"));
                o.setUserEmail(rs.getString("email"));
                orders.add(o);
            }
        }
        return orders;
    }

    /** Updates the status of a purchase order (admin). */
    public boolean updatePurchaseStatus(int orderId, String status) throws SQLException {
        String sql = "UPDATE purchase_orders SET status=? WHERE order_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, orderId);
            return ps.executeUpdate() > 0;
        }
    }

    // ===================== RENTAL ORDERS =====================

    /** Creates a new rental order. */
    public boolean createRentalOrder(RentalOrder order) throws SQLException {
        String sql = "INSERT INTO rental_orders (user_id, car_id, start_date, end_date, total_days, total_amount, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, 'pending')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1,    order.getUserId());
            ps.setInt(2,    order.getCarId());
            ps.setDate(3,   order.getStartDate());
            ps.setDate(4,   order.getEndDate());
            ps.setInt(5,    order.getTotalDays());
            ps.setBigDecimal(6, order.getTotalAmount());
            return ps.executeUpdate() > 0;
        }
    }

    /** Returns rental orders for a specific user. */
    public List<RentalOrder> findRentalOrdersByUser(int userId) throws SQLException {
        List<RentalOrder> orders = new ArrayList<>();
        String sql = "SELECT ro.*, c.model_name, c.price_rent_per_day FROM rental_orders ro " +
                     "JOIN cars c ON ro.car_id = c.car_id " +
                     "WHERE ro.user_id=? ORDER BY ro.created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    RentalOrder o = mapRentalRow(rs);
                    o.setCarModelName(rs.getString("model_name"));
                    o.setPricePerDay(rs.getBigDecimal("price_rent_per_day"));
                    orders.add(o);
                }
            }
        }
        return orders;
    }

    /** Returns all rental orders (admin). */
    public List<RentalOrder> findAllRentalOrders() throws SQLException {
        List<RentalOrder> orders = new ArrayList<>();
        String sql = "SELECT ro.*, c.model_name, u.full_name, u.email FROM rental_orders ro " +
                     "JOIN cars c ON ro.car_id = c.car_id " +
                     "JOIN users u ON ro.user_id = u.user_id " +
                     "ORDER BY ro.created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                RentalOrder o = mapRentalRow(rs);
                o.setCarModelName(rs.getString("model_name"));
                o.setUserFullName(rs.getString("full_name"));
                o.setUserEmail(rs.getString("email"));
                orders.add(o);
            }
        }
        return orders;
    }

    /** Updates the status of a rental order. */
    public boolean updateRentalStatus(int rentalId, String status) throws SQLException {
        String sql = "UPDATE rental_orders SET status=? WHERE rental_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, rentalId);
            return ps.executeUpdate() > 0;
        }
    }

    /** Checks if a car is already rented for overlapping dates. */
    public boolean isCarRentedInPeriod(int carId, java.sql.Date startDate, java.sql.Date endDate) throws SQLException {
        String sql = "SELECT COUNT(*) FROM rental_orders WHERE car_id=? AND status IN ('pending','active') " +
                     "AND NOT (end_date < ? OR start_date > ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, carId);
            ps.setDate(2, startDate);
            ps.setDate(3, endDate);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    // ===================== STATS =====================

    /** Returns total number of purchase orders (admin dashboard). */
    public int countPurchaseOrders() throws SQLException {
        return countFrom("SELECT COUNT(*) FROM purchase_orders");
    }

    /** Returns total number of rental orders (admin dashboard). */
    public int countRentalOrders() throws SQLException {
        return countFrom("SELECT COUNT(*) FROM rental_orders");
    }

    private int countFrom(String sql) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    /** Maps a ResultSet row to a PurchaseOrder. */
    private PurchaseOrder mapPurchaseRow(ResultSet rs) throws SQLException {
        PurchaseOrder o = new PurchaseOrder();
        o.setOrderId(rs.getInt("order_id"));
        o.setUserId(rs.getInt("user_id"));
        o.setCarId(rs.getInt("car_id"));
        o.setOrderDate(rs.getTimestamp("order_date"));
        o.setStatus(rs.getString("status"));
        o.setTotalAmount(rs.getBigDecimal("total_amount"));
        o.setPaymentMethod(rs.getString("payment_method"));
        o.setNotes(rs.getString("notes"));
        return o;
    }

    /** Maps a ResultSet row to a RentalOrder. */
    private RentalOrder mapRentalRow(ResultSet rs) throws SQLException {
        RentalOrder o = new RentalOrder();
        o.setRentalId(rs.getInt("rental_id"));
        o.setUserId(rs.getInt("user_id"));
        o.setCarId(rs.getInt("car_id"));
        o.setStartDate(rs.getDate("start_date"));
        o.setEndDate(rs.getDate("end_date"));
        o.setTotalDays(rs.getInt("total_days"));
        o.setTotalAmount(rs.getBigDecimal("total_amount"));
        o.setStatus(rs.getString("status"));
        o.setCreatedAt(rs.getTimestamp("created_at"));
        return o;
    }
}
