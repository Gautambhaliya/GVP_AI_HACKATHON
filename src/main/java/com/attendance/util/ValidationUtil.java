package com.attendance.util;

public class ValidationUtil {
    
    public static boolean validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        // Simple email validation - just check for @ symbol
        return email.contains("@");
    }
    
    public static boolean validateRole(String role) {
        if (role == null || role.trim().isEmpty()) {
            return false;
        }
        return role.equals("admin") || role.equals("teacher") || role.equals("student");
    }
    
    public static boolean validatePassword(String password) {
        return password != null && !password.isEmpty();
    }
    
    public static boolean validateName(String name) {
        return name != null && !name.trim().isEmpty();
    }
}
