package com.byd.servlet;

import com.byd.model.Car;
import com.byd.service.CarService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * HomeServlet - Handles the home page (/home).
 * Loads featured cars for display.
 */
@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private final CarService carService = new CarService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            List<Car> featuredCars = carService.getAllCars();
            // Show at most 4 cars as featured on homepage
            if (featuredCars.size() > 4) {
                featuredCars = featuredCars.subList(0, 4);
            }
            req.setAttribute("featuredCars", featuredCars);
        } catch (Exception e) {
            req.setAttribute("featuredCars", java.util.Collections.emptyList());
        }
        req.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(req, resp);
    }
}
