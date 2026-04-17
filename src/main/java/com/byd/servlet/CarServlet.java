package com.byd.servlet;

import com.byd.model.Car;
import com.byd.service.CarService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * CarServlet - Handles public car browsing pages:
 *   GET /cars  : All cars
 *   GET /buy   : Cars available for purchase
 *   GET /rent  : Cars available for rent
 */
@WebServlet(urlPatterns = {"/cars", "/buy", "/rent"})
public class CarServlet extends HttpServlet {

    private final CarService carService = new CarService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getServletPath();
        try {
            if ("/buy".equals(path)) {
                List<Car> cars = carService.getCarsForBuy();
                req.setAttribute("cars",      cars);
                req.setAttribute("pageTitle", "Buy a BYD");
                req.setAttribute("mode",      "buy");
                req.getRequestDispatcher("/WEB-INF/views/cars.jsp").forward(req, resp);

            } else if ("/rent".equals(path)) {
                List<Car> cars = carService.getCarsForRent();
                req.setAttribute("cars",      cars);
                req.setAttribute("pageTitle", "Rent a BYD");
                req.setAttribute("mode",      "rent");
                req.getRequestDispatcher("/WEB-INF/views/cars.jsp").forward(req, resp);

            } else {
                // /cars - show all
                List<Car> cars = carService.getAllCars();
                req.setAttribute("cars",      cars);
                req.setAttribute("pageTitle", "All BYD Models");
                req.setAttribute("mode",      "all");
                req.getRequestDispatcher("/WEB-INF/views/cars.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("error", "Could not load car listings. Please try again.");
            req.getRequestDispatcher("/WEB-INF/views/cars.jsp").forward(req, resp);
        }
    }
}
