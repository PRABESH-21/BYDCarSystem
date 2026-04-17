package com.byd.servlet;

import com.byd.service.UserService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * ResetPasswordServlet - Two-step password reset:
 *   Step 1 (GET  /reset-password)          : Show "enter email" form
 *   Step 2 (POST /reset-password, step=1)  : Generate token, show token-entry form
 *   Step 3 (POST /reset-password, step=2)  : Validate token + new password
 *
 * In production, step 2 would email the token link.
 * For this coursework the token is displayed on screen.
 */
@WebServlet("/reset-password")
public class ResetPasswordServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Check if a token was passed in the URL (clicked link)
        String token = req.getParameter("token");
        if (token != null && !token.isEmpty()) {
            req.setAttribute("token", token);
            req.setAttribute("step",  2);
        } else {
            req.setAttribute("step", 1);
        }
        req.getRequestDispatcher("/WEB-INF/views/reset-password.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String step = req.getParameter("step");

        if ("1".equals(step)) {
            // Step 1: request reset token
            String email = req.getParameter("email");
            String token = userService.initiatePasswordReset(email);

            if (token == null) {
                req.setAttribute("error", "No account found with that email address.");
                req.setAttribute("step",  1);
            } else {
                // In production: send email with link containing token
                // For demo: display the token so user can copy-paste
                req.setAttribute("token",   token);
                req.setAttribute("step",    2);
                req.setAttribute("success", "A reset token has been generated (shown below for demo purposes).");
            }
            req.getRequestDispatcher("/WEB-INF/views/reset-password.jsp").forward(req, resp);

        } else if ("2".equals(step)) {
            // Step 2: apply new password
            String token           = req.getParameter("token");
            String newPassword     = req.getParameter("newPassword");
            String confirmPassword = req.getParameter("confirmPassword");

            String error = userService.resetPassword(token, newPassword, confirmPassword);

            if (error != null) {
                req.setAttribute("error", error);
                req.setAttribute("token", token);
                req.setAttribute("step",  2);
                req.getRequestDispatcher("/WEB-INF/views/reset-password.jsp").forward(req, resp);
            } else {
                resp.sendRedirect(req.getContextPath() + "/login?success=passwordreset");
            }
        }
    }
}
