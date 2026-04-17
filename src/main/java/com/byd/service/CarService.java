package com.byd.service;

import com.byd.dao.CarDAO;
import com.byd.dao.OrderDAO;
import com.byd.model.Car;
import com.byd.model.PurchaseOrder;
import com.byd.model.RentalOrder;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * CarService - Business logic for car browsing, buying, and renting.
 */
public class CarService {

    private final CarDAO  carDAO  = new CarDAO();
    private final OrderDAO orderDAO = new OrderDAO();

    /** Returns all cars available for purchase. */
    public List<Car> getCarsForBuy() throws SQLException {
        return carDAO.findAvailableForBuy();
    }

    /** Returns all cars available for rent. */
    public List<Car> getCarsForRent() throws SQLException {
        return carDAO.findAvailableForRent();
    }

    /** Returns all cars (browsing / admin). */
    public List<Car> getAllCars() throws SQLException {
        return carDAO.findAll();
    }

    /** Returns a single car by ID. */
    public Car getCarById(int carId) throws SQLException {
        return carDAO.findById(carId);
    }

    /**
     * Places a purchase order for a car.
     *
     * @return null on success, or error message
     */
    public String buyCar(int userId, int carId, String paymentMethod, String notes) {
        try {
            Car car = carDAO.findById(carId);
            if (car == null) return "Car not found.";
            if (!car.isAvailableBuy() || car.getStockQty() <= 0) return "This car is no longer available for purchase.";

            PurchaseOrder order = new PurchaseOrder();
            order.setUserId(userId);
            order.setCarId(carId);
            order.setTotalAmount(car.getPriceBuy());
            order.setPaymentMethod(paymentMethod);
            order.setNotes(notes);

            boolean ordered = orderDAO.createPurchaseOrder(order);
            if (ordered) carDAO.decrementStock(carId);
            return ordered ? null : "Order placement failed. Please try again.";

        } catch (SQLException e) {
            e.printStackTrace();
            return "A database error occurred while placing your order.";
        }
    }

    /**
     * Places a rental order for a car.
     *
     * @return null on success, or error message
     */
    public String rentCar(int userId, int carId, String startDateStr, String endDateStr) {
        try {
            Car car = carDAO.findById(carId);
            if (car == null) return "Car not found.";
            if (!car.isAvailableRent()) return "This car is not available for rent.";

            LocalDate start = LocalDate.parse(startDateStr);
            LocalDate end   = LocalDate.parse(endDateStr);

            if (!start.isBefore(end))    return "End date must be after start date.";
            if (start.isBefore(LocalDate.now())) return "Start date cannot be in the past.";

            long days = ChronoUnit.DAYS.between(start, end);
            if (days < 1) return "Minimum rental period is 1 day.";

            Date sqlStart = Date.valueOf(start);
            Date sqlEnd   = Date.valueOf(end);

            if (orderDAO.isCarRentedInPeriod(carId, sqlStart, sqlEnd))
                return "This car is already booked for the selected dates. Please choose different dates.";

            BigDecimal total = car.getPriceRentPerDay().multiply(BigDecimal.valueOf(days));

            RentalOrder order = new RentalOrder();
            order.setUserId(userId);
            order.setCarId(carId);
            order.setStartDate(sqlStart);
            order.setEndDate(sqlEnd);
            order.setTotalDays((int) days);
            order.setTotalAmount(total);

            return orderDAO.createRentalOrder(order) ? null : "Rental booking failed. Please try again.";

        } catch (java.time.format.DateTimeParseException e) {
            return "Invalid date format. Please use YYYY-MM-DD.";
        } catch (SQLException e) {
            e.printStackTrace();
            return "A database error occurred during booking.";
        }
    }

    /** Returns purchase orders for a user. */
    public List<PurchaseOrder> getPurchaseOrdersByUser(int userId) throws SQLException {
        return orderDAO.findPurchaseOrdersByUser(userId);
    }

    /** Returns rental orders for a user. */
    public List<RentalOrder> getRentalOrdersByUser(int userId) throws SQLException {
        return orderDAO.findRentalOrdersByUser(userId);
    }

    /** Admin: all purchase orders. */
    public List<PurchaseOrder> getAllPurchaseOrders() throws SQLException {
        return orderDAO.findAllPurchaseOrders();
    }

    /** Admin: all rental orders. */
    public List<RentalOrder> getAllRentalOrders() throws SQLException {
        return orderDAO.findAllRentalOrders();
    }

    /** Admin: CRUD for cars. */
    public boolean addCar(Car car) throws SQLException       { return carDAO.createCar(car); }
    public boolean updateCar(Car car) throws SQLException    { return carDAO.updateCar(car); }
    public boolean deleteCar(int carId) throws SQLException  { return carDAO.deleteCar(carId); }

    /** Admin: update order statuses. */
    public boolean updatePurchaseStatus(int orderId, String status) throws SQLException {
        return orderDAO.updatePurchaseStatus(orderId, status);
    }
    public boolean updateRentalStatus(int rentalId, String status) throws SQLException {
        return orderDAO.updateRentalStatus(rentalId, status);
    }
}
