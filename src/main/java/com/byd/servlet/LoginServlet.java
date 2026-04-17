package com.byd.servlet;

import com.byd.model.User;
import com.byd.service.UserService;
import com.byd.util.CookieUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * LoginServlet - Handles GET (show form) and POST (authenticate).
 * Sets session and optional "Remember Me" cookie on success.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Pre-fill email from Remember Me cookie
        String remembered = CookieUtil.getCookieValue(req, CookieUtil.REMEMBER_ME_COOKIE);
        if (remembered != null) {
            req.setAttribute("rememberedEmail", remembered);
        }
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String email      = req.getParameter("email");
        String password   = req.getParameter("password");
        String rememberMe = req.getParameter("rememberMe"); // checkbox value

        String[] error = {null};
        User user = userService.login(email, password, error);

        if (user == null) {
            req.setAttribute("error",    error[0]);
            req.setAttribute("emailVal", email);
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }

        // Create session
        HttpSession session = req.getSession(true);
        session.setAttribute("loggedUser", user);
        session.setAttribute("userId",     user.getUserId());
        session.setAttribute("userRole",   user.getRole());
        session.setMaxInactiveInterval(60 * 30); // 30 minutes

        // Handle Remember Me cookie
        if ("on".equals(rememberMe) || "true".equals(rememberMe)) {
            CookieUtil.setRememberMe(resp, user.getEmail());
        } else {
            CookieUtil.clearRememberMe(resp);
        }

        // Redirect based on role
        String redirect = req.getParameter("redirect");
        if (redirect != null && !redirect.isEmpty() && redirect.startsWith("/")) {
            resp.sendRedirect(redirect);
        } else if (user.isAdmin()) {
            resp.sendRedirect(req.getContextPath() + "/admin/dashboard");
        } else {
            resp.sendRedirect(req.getContextPath() + "/home");
        }
    }
}
