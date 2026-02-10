package com.attendance.dao;

import com.attendance.util.DBConnection;
import java.sql.*;
import java.util.*;

public class CourseDAO {
    
    public long getTotalCount() throws SQLException {
        String query = "SELECT COUNT(*) as total FROM courses";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                return rs.getLong("total");
            }
        }
        return 0;
    }
    
    public List<Map<String, Object>> getAllCourses() throws SQLException {
        String query = "SELECT course_id, course_code, course_name, semester, max_marks FROM courses";
        List<Map<String, Object>> courses = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Map<String, Object> course = new HashMap<>();
                course.put("course_id", rs.getInt("course_id"));
                course.put("course_code", rs.getString("course_code"));
                course.put("course_name", rs.getString("course_name"));
                course.put("semester", rs.getInt("semester"));
                course.put("max_marks", rs.getInt("max_marks"));
                courses.add(course);
            }
        }
        return courses;
    }
    
    public boolean addCourse(String courseCode, String courseName, int semester, int maxMarks) throws SQLException {
        String query = "INSERT INTO courses (course_code, course_name, semester, max_marks) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, courseCode);
            ps.setString(2, courseName);
            ps.setInt(3, semester);
            ps.setInt(4, maxMarks);
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean deleteCourse(int courseId) throws SQLException {
        String query = "DELETE FROM courses WHERE course_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, courseId);
            return ps.executeUpdate() > 0;
        }
    }
}
