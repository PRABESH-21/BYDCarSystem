package com.byd.util;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * CookieUtil - Helper methods for creating, reading and deleting cookies.
 * Used for "Remember Me" and user preference features.
 */
public class CookieUtil {

    public static final String REMEMBER_ME_COOKIE = "byd_remember";
    public static final String THEME_COOKIE        = "byd_theme";
    public static final int    MAX_AGE_30_DAYS     = 60 * 60 * 24 * 30;  // 30 days in seconds

    private CookieUtil() {}

    /**
     * Creates and adds a cookie to the response.
     *
     * @param response HttpServletResponse
     * @param name     cookie name
     * @param value    cookie value
     * @param maxAge   max age in seconds (-1 = session only, 0 = delete)
     */
    public static void addCookie(HttpServletResponse response,
                                  String name, String value, int maxAge) {
        Cookie cookie = new Cookie(name, value);
        cookie.setMaxAge(maxAge);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        response.addCookie(cookie);
    }

    /**
     * Retrieves a cookie value by name from the request.
     *
     * @param request HttpServletRequest
     * @param name    cookie name
     * @return cookie value, or null if not found
     */
    public static String getCookieValue(HttpServletRequest request, String name) {
        if (request.getCookies() == null) return null;
        for (Cookie cookie : request.getCookies()) {
            if (name.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }
        return null;
    }

    /**
     * Deletes a cookie by setting its max-age to 0.
     *
     * @param response HttpServletResponse
     * @param name     cookie name
     */
    public static void deleteCookie(HttpServletResponse response, String name) {
        Cookie cookie = new Cookie(name, "");
        cookie.setMaxAge(0);
        cookie.setPath("/");
        response.addCookie(cookie);
    }

    /**
     * Sets a "Remember Me" cookie storing the user's email.
     */
    public static void setRememberMe(HttpServletResponse response, String email) {
        addCookie(response, REMEMBER_ME_COOKIE, email, MAX_AGE_30_DAYS);
    }

    /**
     * Clears the "Remember Me" cookie.
     */
    public static void clearRememberMe(HttpServletResponse response) {
        deleteCookie(response, REMEMBER_ME_COOKIE);
    }
}
