package com.byd.servlet;

import com.byd.service.UserService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * RegisterServlet - Handles new customer registration.
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String fullName        = req.getParameter("fullName");
        String email           = req.getParameter("email");
        String phone           = req.getParameter("phone");
        String password        = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        String error = userService.register(fullName, email, phone, password, confirmPassword);

        if (error != null) {
            req.setAttribute("error",    error);
            req.setAttribute("fullName", fullName);
            req.setAttribute("emailVal", email);
            req.setAttribute("phoneVal", phone);
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
            return;
        }

        // Success - redirect to login with message
        resp.sendRedirect(req.getContextPath() + "/login?success=registered");
    }
}
