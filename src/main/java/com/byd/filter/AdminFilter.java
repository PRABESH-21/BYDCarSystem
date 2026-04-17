package com.byd.filter;

import com.byd.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * AdminFilter - Ensures only admin users can access /admin/* routes.
 * Runs after AuthFilter (user is already confirmed logged-in).
 */
public class AdminFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest  request  = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("loggedUser") : null;

        if (user != null && user.isAdmin()) {
            chain.doFilter(req, res);
        } else {
            response.sendRedirect(request.getContextPath() + "/home?error=unauthorized");
        }
    }
}
