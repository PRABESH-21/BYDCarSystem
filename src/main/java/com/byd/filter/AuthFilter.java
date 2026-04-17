package com.byd.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * AuthFilter - Redirects unauthenticated users to the login page.
 * Applied to all /customer/* and /admin/* URLs.
 */
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest  request  = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        HttpSession session = request.getSession(false);
        boolean loggedIn    = (session != null && session.getAttribute("loggedUser") != null);

        if (!loggedIn) {
            response.sendRedirect(request.getContextPath() + "/login?redirect=" +
                    request.getRequestURI());
        } else {
            chain.doFilter(req, res);
        }
    }
}
