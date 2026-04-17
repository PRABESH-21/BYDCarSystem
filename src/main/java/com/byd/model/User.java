package com.byd.model;

import java.sql.Timestamp;

/**
 * User - Model representing a registered user/admin in the BYD system.
 * Maps to the `users` table in the database.
 */
public class User {

    private int       userId;
    private String    fullName;
    private String    email;
    private String    phone;
    private String    passwordHash;
    private String    role;          // "admin" or "customer"
    private boolean   isLocked;
    private int       failedAttempts;
    private String    resetToken;
    private Timestamp resetTokenExpiry;
    private Timestamp createdAt;

    public User() {}

    // --- Getters and Setters ---

    public int getUserId()                    { return userId; }
    public void setUserId(int userId)         { this.userId = userId; }

    public String getFullName()               { return fullName; }
    public void setFullName(String fullName)  { this.fullName = fullName; }

    public String getEmail()                  { return email; }
    public void setEmail(String email)        { this.email = email; }

    public String getPhone()                  { return phone; }
    public void setPhone(String phone)        { this.phone = phone; }

    public String getPasswordHash()                       { return passwordHash; }
    public void setPasswordHash(String passwordHash)      { this.passwordHash = passwordHash; }

    public String getRole()                   { return role; }
    public void setRole(String role)          { this.role = role; }

    public boolean isLocked()                 { return isLocked; }
    public void setLocked(boolean locked)     { isLocked = locked; }

    public int getFailedAttempts()                        { return failedAttempts; }
    public void setFailedAttempts(int failedAttempts)     { this.failedAttempts = failedAttempts; }

    public String getResetToken()                         { return resetToken; }
    public void setResetToken(String resetToken)          { this.resetToken = resetToken; }

    public Timestamp getResetTokenExpiry()                         { return resetTokenExpiry; }
    public void setResetTokenExpiry(Timestamp resetTokenExpiry)    { this.resetTokenExpiry = resetTokenExpiry; }

    public Timestamp getCreatedAt()                       { return createdAt; }
    public void setCreatedAt(Timestamp createdAt)         { this.createdAt = createdAt; }

    /** Convenience method to check role. */
    public boolean isAdmin()    { return "admin".equalsIgnoreCase(role); }
    public boolean isCustomer() { return "customer".equalsIgnoreCase(role); }

    @Override
    public String toString() {
        return "User{userId=" + userId + ", fullName='" + fullName + "', email='" + email + "', role='" + role + "'}";
    }
}
