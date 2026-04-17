package com.byd.servlet;

import com.byd.dao.OrderDAO;
import com.byd.dao.UserDAO;
import com.byd.model.Car;
import com.byd.service.CarService;
import com.byd.service.UserService;
import com.byd.util.ValidationUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

/**
 * AdminServlet - Handles all admin dashboard routes.
 * Protected by AuthFilter + AdminFilter.
 *
 * Routes:
 *   GET/POST /admin/dashboard  - overview stats
 *   GET/POST /admin/cars       - manage cars (CRUD)
 *   GET/POST /admin/users      - manage users
 *   GET/POST /admin/orders     - manage orders
 */
@WebServlet("/admin/*")
public class AdminServlet extends HttpServlet {

    private final CarService  carService  = new CarService();
    private final UserService userService = new UserService();
    private final UserDAO     userDAO     = new UserDAO();
    private final OrderDAO    orderDAO    = new OrderDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getServletPath();
        try {
            switch (path) {
                case "/admin/dashboard" -> loadDashboard(req, resp);
                case "/admin/cars"      -> loadCars(req, resp);
                case "/admin/users"     -> loadUsers(req, resp);
                case "/admin/orders"    -> loadOrders(req, resp);
                default                 -> resp.sendRedirect(req.getContextPath() + "/admin/dashboard");
            }
        } catch (Exception e) {
            req.setAttribute("error", "An error occurred: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path   = req.getServletPath();
        String action = req.getParameter("action");
        try {
            if ("/admin/cars".equals(path)) {
                handleCarAction(action, req, resp);
            } else if ("/admin/users".equals(path)) {
                handleUserAction(action, req, resp);
            } else if ("/admin/orders".equals(path)) {
                handleOrderAction(action, req, resp);
            }
        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/admin/dashboard?error=action_failed");
        }
    }

    // ===================== LOADERS =====================

    private void loadDashboard(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        req.setAttribute("totalCars",       carService.getAllCars().size());
        req.setAttribute("totalUsers",      userDAO.findAll().size());
        req.setAttribute("totalPurchases",  orderDAO.countPurchaseOrders());
        req.setAttribute("totalRentals",    orderDAO.countRentalOrders());
        req.setAttribute("recentPurchases", carService.getAllPurchaseOrders());
        req.setAttribute("pageTitle",       "Dashboard");
        req.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(req, resp);
    }

    private void loadCars(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        req.setAttribute("cars",      carService.getAllCars());
        req.setAttribute("pageTitle", "Manage Cars");
        req.getRequestDispatcher("/WEB-INF/views/admin/cars.jsp").forward(req, resp);
    }

    private void loadUsers(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        req.setAttribute("users",     userDAO.findAll());
        req.setAttribute("pageTitle", "Manage Users");
        req.getRequestDispatcher("/WEB-INF/views/admin/users.jsp").forward(req, resp);
    }

    private void loadOrders(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        req.setAttribute("purchaseOrders", carService.getAllPurchaseOrders());
        req.setAttribute("rentalOrders",   carService.getAllRentalOrders());
        req.setAttribute("pageTitle",      "Manage Orders");
        req.getRequestDispatcher("/WEB-INF/views/admin/orders.jsp").forward(req, resp);
    }

    // ===================== ACTIONS =====================

    private void handleCarAction(String action, HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        if ("add".equals(action) || "edit".equals(action)) {
            Car car = new Car();
            if ("edit".equals(action)) {
                car.setCarId(Integer.parseInt(req.getParameter("carId")));
            }
            car.setModelName(ValidationUtil.sanitise(req.getParameter("modelName")));
            car.setCategory(req.getParameter("category"));
            car.setYear(Integer.parseInt(req.getParameter("year")));
            car.setColor(req.getParameter("color"));
            car.setPriceBuy(new BigDecimal(req.getParameter("priceBuy")));
            car.setPriceRentPerDay(new BigDecimal(req.getParameter("priceRentPerDay")));
            car.setRangeKm(Integer.parseInt(req.getParameter("rangeKm")));
            car.setBatteryKwh(new BigDecimal(req.getParameter("batteryKwh")));
            car.setSeats(Integer.parseInt(req.getParameter("seats")));
            car.setDescription(req.getParameter("description"));
            car.setImageUrl(req.getParameter("imageUrl"));
            car.setAvailableBuy("on".equals(req.getParameter("availableBuy")));
            car.setAvailableRent("on".equals(req.getParameter("availableRent")));
            car.setStockQty(Integer.parseInt(req.getParameter("stockQty")));
            car.setMileage("0 km");

            if ("add".equals(action)) carService.addCar(car);
            else                      carService.updateCar(car);

        } else if ("delete".equals(action)) {
            int carId = Integer.parseInt(req.getParameter("carId"));
            carService.deleteCar(carId);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/cars?success=saved");
    }

    private void handleUserAction(String action, HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        int userId = Integer.parseInt(req.getParameter("userId"));
        if ("unlock".equals(action)) {
            userDAO.unlockUser(userId);
        } else if ("delete".equals(action)) {
            userDAO.deleteUser(userId);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/users?success=updated");
    }

    private void handleOrderAction(String action, HttpServletRequest req, HttpServletResponse resp)
            throws Exception {
        String type   = req.getParameter("type");
        String status = req.getParameter("status");

        if ("purchase".equals(type)) {
            int orderId = Integer.parseInt(req.getParameter("orderId"));
            carService.updatePurchaseStatus(orderId, status);
        } else if ("rental".equals(type)) {
            int rentalId = Integer.parseInt(req.getParameter("rentalId"));
            carService.updateRentalStatus(rentalId, status);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/orders?success=updated");
    }
}