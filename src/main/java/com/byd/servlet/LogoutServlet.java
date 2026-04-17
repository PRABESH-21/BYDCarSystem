package com.byd.servlet;

import com.byd.util.CookieUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * LogoutServlet - Invalidates session and clears cookies, then redirects to login.
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null) session.invalidate();

        // Clear Remember Me cookie
        CookieUtil.clearRememberMe(resp);

        resp.sendRedirect(req.getContextPath() + "/login?success=loggedout");
    }
}
