package com.attendance.dao;

import com.attendance.util.DBConnection;
import java.sql.*;
import java.util.*;

public class PerformanceSummaryDAO {
    
    public Map<String, Object> getPerformanceSummary(int studentId) throws SQLException {
        String query = "SELECT gpa, attendance_percentage, academic_status FROM performance_summary WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Map<String, Object> summary = new HashMap<>();
                    summary.put("gpa", rs.getDouble("gpa"));
                    summary.put("attendance_percentage", rs.getDouble("attendance_percentage"));
                    summary.put("academic_status", rs.getString("academic_status"));
                    return summary;
                }
            }
        }
        return null;
    }
    
    public boolean updatePerformanceSummary(int studentId, double gpa, double attendancePercentage) throws SQLException {
        String academicStatus = gpa >= 6.0 ? "Good" : gpa >= 4.0 ? "Average" : "Poor";
        String query = "INSERT INTO performance_summary (student_id, gpa, attendance_percentage, academic_status) VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE gpa = ?, attendance_percentage = ?, academic_status = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, studentId);
            ps.setDouble(2, gpa);
            ps.setDouble(3, attendancePercentage);
            ps.setString(4, academicStatus);
            ps.setDouble(5, gpa);
            ps.setDouble(6, attendancePercentage);
            ps.setString(7, academicStatus);
            return ps.executeUpdate() > 0;
        }
    }
}
