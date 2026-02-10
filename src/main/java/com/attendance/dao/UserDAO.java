package com.attendance.dao;

import com.attendance.model.User;
import com.attendance.util.DBConnection;
import java.sql.*;
import java.util.*;

public class UserDAO {
    
    public User authenticateUser(String email, String password, String role) throws SQLException {
        String query = "SELECT * FROM users WHERE email = ? AND role = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, email);
            ps.setString(2, role);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String storedPassword = rs.getString("password");
                    if (storedPassword.equals(password)) {
                        User user = new User();
                        user.setUserId(rs.getInt("user_id"));
                        user.setEmail(rs.getString("email"));
                        user.setRole(rs.getString("role"));
                        user.setName(rs.getString("name"));
                        user.setStatus(rs.getString("status"));
                        return user;
                    }
                }
            }
        }
        return null;
    }
    
    public List<Map<String, Object>> getTeachersList() throws SQLException {
        String query = "SELECT user_id, name, email, status FROM users WHERE role = 'teacher'";
        List<Map<String, Object>> teachers = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Map<String, Object> teacher = new HashMap<>();
                teacher.put("user_id", rs.getInt("user_id"));
                teacher.put("name", rs.getString("name"));
                teacher.put("email", rs.getString("email"));
                teacher.put("status", rs.getString("status"));
                teachers.add(teacher);
            }
        }
        return teachers;
    }
    
    public List<Map<String, Object>> getStudentsList() throws SQLException {
        String query = "SELECT user_id, name, email, status FROM users WHERE role = 'student'";
        List<Map<String, Object>> students = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Map<String, Object> student = new HashMap<>();
                student.put("user_id", rs.getInt("user_id"));
                student.put("name", rs.getString("name"));
                student.put("email", rs.getString("email"));
                student.put("status", rs.getString("status"));
                students.add(student);
            }
        }
        return students;
    }
    
    public boolean addTeacher(String email, String name, String password, String department, String phone) throws SQLException {
        String userQuery = "INSERT INTO users (email, name, password, role, status) VALUES (?, ?, ?, 'teacher', 'active')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(userQuery)) {
            ps.setString(1, email);
            ps.setString(2, name);
            ps.setString(3, password);
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean addStudent(String email, String name, String password, String rollNo, int batchId, String phone) throws SQLException {
        String userQuery = "INSERT INTO users (email, name, password, role, status) VALUES (?, ?, ?, 'student', 'active')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(userQuery)) {
            ps.setString(1, email);
            ps.setString(2, name);
            ps.setString(3, password);
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean deleteTeacher(int userId) throws SQLException {
        String query = "DELETE FROM users WHERE user_id = ? AND role = 'teacher'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;
        }
    }
}
