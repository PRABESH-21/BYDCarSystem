
package com.byd.service;

import com.byd.dao.UserDAO;
import com.byd.model.User;
import com.byd.util.PasswordUtil;
import com.byd.util.ValidationUtil;

import java.sql.SQLException;

/**
 * UserService - Business logic layer for user management.
 * Sits between the Servlet (Controller) and UserDAO (Data layer).
 */
public class UserService {

    private final UserDAO userDAO = new UserDAO();

    /**
     * Registers a new customer account.
     *
     * @return null on success, or an error message string
     */
    public String register(String fullName, String email, String phone, String password, String confirmPassword) {
        // --- Validation ---
        String nameError = ValidationUtil.validateFullName(fullName);
        if (nameError != null) return nameError;

        if (!ValidationUtil.isValidEmail(email))
            return "Please enter a valid email address.";

        if (!ValidationUtil.isValidPhone(phone))
            return "Phone number must contain only digits (7–15 characters).";

        if (!ValidationUtil.isNotEmpty(password))
            return "Password is required.";

        if (!ValidationUtil.isStrongPassword(password))
            return "Password must be at least 8 characters, include an uppercase letter, a digit, and a special character.";

        if (!password.equals(confirmPassword))
            return "Passwords do not match.";

        try {
            // Check for duplicate email
            if (userDAO.findByEmail(email) != null)
                return "An account with this email already exists.";

            // Check for duplicate phone
            if (userDAO.findByPhone(phone) != null)
                return "An account with this phone number already exists.";

            // Create user
            User user = new User();
            user.setFullName(fullName.trim());
            user.setEmail(email.trim().toLowerCase());
            user.setPhone(phone.trim());
            user.setPasswordHash(PasswordUtil.hash(password));
            user.setRole("customer");

            if (!userDAO.createUser(user))
                return "Registration failed. Please try again.";

            return null; // Success

        } catch (SQLException e) {
            e.printStackTrace();
            return "A database error occurred. Please try again later.";
        }
    }

    /**
     * Authenticates a user by email and password.
     *
     * @return the authenticated User, or null if failed (error stored in result[0])
     */
    public User login(String email, String password, String[] errorOut) {
        if (!ValidationUtil.isNotEmpty(email) || !ValidationUtil.isNotEmpty(password)) {
            errorOut[0] = "Email and password are required.";
            return null;
        }

        try {
            User user = userDAO.findByEmail(email.trim().toLowerCase());

            if (user == null) {
                errorOut[0] = "No account found with this email.";
                return null;
            }

            if (user.isLocked()) {
                errorOut[0] = "Your account has been temporarily locked due to too many failed login attempts. Please reset your password.";
                return null;
            }

            if (!PasswordUtil.verify(password, user.getPasswordHash())) {
                userDAO.recordFailedLogin(user.getUserId());
                int remaining = UserDAO.MAX_FAILED_ATTEMPTS - (user.getFailedAttempts() + 1);
                if (remaining <= 0) {
                    errorOut[0] = "Account locked due to too many failed attempts. Please reset your password.";
                } else {
                    errorOut[0] = "Incorrect password. " + remaining + " attempt(s) remaining before lock.";
                }
                return null;
            }

            // Success - reset failed attempts
            userDAO.resetFailedAttempts(user.getUserId());
            return user;

        } catch (SQLException e) {
            e.printStackTrace();
            errorOut[0] = "A database error occurred.";
            return null;
        }
    }

    /**
     * Initiates a password reset by generating a token for the given email.
     *
     * @return the generated token, or null if email not found
     */
    public String initiatePasswordReset(String email) {
        if (!ValidationUtil.isValidEmail(email)) return null;
        try {
            String token = PasswordUtil.generateResetToken();
            boolean stored = userDAO.setResetToken(email.trim().toLowerCase(), token);
            return stored ? token : null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Resets password using a valid token.
     *
     * @return null on success, or error message
     */
    public String resetPassword(String token, String newPassword, String confirmPassword) {
        if (!ValidationUtil.isStrongPassword(newPassword))
            return "Password must be at least 8 characters with uppercase, digit, and special character.";
        if (!newPassword.equals(confirmPassword))
            return "Passwords do not match.";
        try {
            User user = userDAO.findByResetToken(token);
            if (user == null) return "Reset link is invalid or has expired.";
            boolean updated = userDAO.updatePasswordByToken(token, PasswordUtil.hash(newPassword));
            return updated ? null : "Failed to update password. Please try again.";
        } catch (SQLException e) {
            e.printStackTrace();
            return "A database error occurred.";
        }
    }

    /**
     * Updates user profile.
     *
     * @return null on success, or error message
     */
    public String updateProfile(int userId, String fullName, String phone,
                                 String currentPassword, String newPassword, String confirmNew) {
        String nameError = ValidationUtil.validateFullName(fullName);
        if (nameError != null) return nameError;

        if (!ValidationUtil.isValidPhone(phone))
            return "Invalid phone number format.";

        try {
            User user = userDAO.findById(userId);
            if (user == null) return "User not found.";

            user.setFullName(fullName.trim());
            user.setPhone(phone.trim());

            // Update password only if provided
            if (ValidationUtil.isNotEmpty(newPassword)) {
                if (!PasswordUtil.verify(currentPassword, user.getPasswordHash()))
                    return "Current password is incorrect.";
                if (!ValidationUtil.isStrongPassword(newPassword))
                    return "New password must meet strength requirements.";
                if (!newPassword.equals(confirmNew))
                    return "New passwords do not match.";
                user.setPasswordHash(PasswordUtil.hash(newPassword));
            }

            return userDAO.updateProfile(user) ? null : "Profile update failed.";
        } catch (SQLException e) {
            e.printStackTrace();
            return "A database error occurred.";
        }
    }

    public User findById(int userId) {
        try { return userDAO.findById(userId); }
        catch (SQLException e) { e.printStackTrace(); return null; }
    }
}
