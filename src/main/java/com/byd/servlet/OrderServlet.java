package com.byd.servlet;

import com.byd.model.Car;
import com.byd.model.User;
import com.byd.service.CarService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * OrderServlet - Handles car purchase flow (protected: /customer/order).
 *   GET  /customer/order?carId=X  : Show purchase confirmation page
 *   POST /customer/order           : Place the order
 */
@WebServlet("/customer/order")
public class OrderServlet extends HttpServlet {

    private final CarService carService = new CarService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String carIdStr = req.getParameter("carId");
        if (carIdStr == null) { resp.sendRedirect(req.getContextPath() + "/buy"); return; }

        try {
            int carId = Integer.parseInt(carIdStr);
            Car car   = carService.getCarById(carId);
            if (car == null || !car.isAvailableBuy()) {
                resp.sendRedirect(req.getContextPath() + "/buy?error=unavailable");
                return;
            }
            req.setAttribute("car", car);
            req.getRequestDispatcher("/WEB-INF/views/order.jsp").forward(req, resp);
        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/buy?error=invalid");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User   user          = (User) req.getSession().getAttribute("loggedUser");
        String carIdStr      = req.getParameter("carId");
        String paymentMethod = req.getParameter("paymentMethod");
        String notes         = req.getParameter("notes");

        try {
            int    carId = Integer.parseInt(carIdStr);
            String error = carService.buyCar(user.getUserId(), carId, paymentMethod, notes);

            if (error != null) {
                Car car = carService.getCarById(carId);
                req.setAttribute("car",   car);
                req.setAttribute("error", error);
                req.getRequestDispatcher("/WEB-INF/views/order.jsp").forward(req, resp);
            } else {
                resp.sendRedirect(req.getContextPath() + "/customer/profile?tab=orders&success=ordered");
            }
        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/buy?error=failed");
        }
    }
}
