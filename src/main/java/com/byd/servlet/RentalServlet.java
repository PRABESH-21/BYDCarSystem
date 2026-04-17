package com.byd.servlet;

import com.byd.model.Car;
import com.byd.model.User;
import com.byd.service.CarService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * RentalServlet - Handles car rental flow (protected: /customer/rental).
 *   GET  /customer/rental?carId=X  : Show rental form
 *   POST /customer/rental           : Place the rental booking
 */
@WebServlet("/customer/rental")
public class RentalServlet extends HttpServlet {

    private final CarService carService = new CarService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String carIdStr = req.getParameter("carId");
        if (carIdStr == null) { resp.sendRedirect(req.getContextPath() + "/rent"); return; }

        try {
            int carId = Integer.parseInt(carIdStr);
            Car car   = carService.getCarById(carId);
            if (car == null || !car.isAvailableRent()) {
                resp.sendRedirect(req.getContextPath() + "/rent?error=unavailable");
                return;
            }
            req.setAttribute("car", car);
            req.getRequestDispatcher("/WEB-INF/views/rental.jsp").forward(req, resp);
        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/rent?error=invalid");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User   user      = (User) req.getSession().getAttribute("loggedUser");
        String carIdStr  = req.getParameter("carId");
        String startDate = req.getParameter("startDate");
        String endDate   = req.getParameter("endDate");

        try {
            int    carId = Integer.parseInt(carIdStr);
            String error = carService.rentCar(user.getUserId(), carId, startDate, endDate);

            if (error != null) {
                Car car = carService.getCarById(carId);
                req.setAttribute("car",       car);
                req.setAttribute("error",     error);
                req.setAttribute("startDate", startDate);
                req.setAttribute("endDate",   endDate);
                req.getRequestDispatcher("/WEB-INF/views/rental.jsp").forward(req, resp);
            } else {
                resp.sendRedirect(req.getContextPath() + "/customer/profile?tab=rentals&success=booked");
            }
        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/rent?error=failed");
        }
    }
}
