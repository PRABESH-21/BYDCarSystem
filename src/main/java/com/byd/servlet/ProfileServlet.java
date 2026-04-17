package com.byd.servlet;

import com.byd.model.User;
import com.byd.service.CarService;
import com.byd.service.UserService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * ProfileServlet - Customer profile, order history and password update.
 * Protected by AuthFilter (/customer/*).
 */
@WebServlet("/customer/profile")
public class ProfileServlet extends HttpServlet {

    private final UserService userService = new UserService();
    private final CarService  carService  = new CarService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("loggedUser");
        loadProfileData(req, user.getUserId());
        req.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User   user         = (User) req.getSession().getAttribute("loggedUser");
        String fullName     = req.getParameter("fullName");
        String phone        = req.getParameter("phone");
        String currentPass  = req.getParameter("currentPassword");
        String newPass      = req.getParameter("newPassword");
        String confirmPass  = req.getParameter("confirmPassword");

        String error = userService.updateProfile(
                user.getUserId(), fullName, phone, currentPass, newPass, confirmPass);

        if (error != null) {
            req.setAttribute("error", error);
        } else {
            // Refresh session user
            User updated = userService.findById(user.getUserId());
            req.getSession().setAttribute("loggedUser", updated);
            req.setAttribute("success", "Profile updated successfully.");
        }

        loadProfileData(req, user.getUserId());
        req.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(req, resp);
    }

    /** Loads purchase and rental orders into request attributes. */
    private void loadProfileData(HttpServletRequest req, int userId) {
        try {
            req.setAttribute("purchaseOrders", carService.getPurchaseOrdersByUser(userId));
            req.setAttribute("rentalOrders",   carService.getRentalOrdersByUser(userId));
            req.setAttribute("profileUser",    userService.findById(userId));
        } catch (Exception e) {
            req.setAttribute("dataError", "Could not load order history.");
        }
    }
}
