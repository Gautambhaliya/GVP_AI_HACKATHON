package com.attendance.dao;

import com.attendance.util.DBConnection;
import java.sql.*;
import java.util.*;

public class AttendanceDAO {
    
    public boolean markAttendance(int studentId, int courseId, String attendanceDate, String status) throws SQLException {
        String query = "INSERT INTO attendance (student_id, course_id, attendance_date, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setString(3, attendanceDate);
            ps.setString(4, status);
            return ps.executeUpdate() > 0;
        }
    }
    
    public Map<String, Object> getStudentAttendance(int studentId) throws SQLException {
        String query = "SELECT COUNT(*) as total, SUM(CASE WHEN status='present' THEN 1 ELSE 0 END) as present FROM attendance WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Map<String, Object> attendance = new HashMap<>();
                    attendance.put("total", rs.getInt("total"));
                    attendance.put("present", rs.getInt("present"));
                    return attendance;
                }
            }
        }
        return null;
    }
    
    public Map<String, Object> getAttendanceReport(int courseId) throws SQLException {
        String query = "SELECT student_id, COUNT(*) as total, SUM(CASE WHEN status='present' THEN 1 ELSE 0 END) as present FROM attendance WHERE course_id = ? GROUP BY student_id";
        Map<String, Object> report = new HashMap<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Map<String, Object>> records = new ArrayList<>();
                while (rs.next()) {
                    Map<String, Object> record = new HashMap<>();
                    record.put("student_id", rs.getInt("student_id"));
                    record.put("total", rs.getInt("total"));
                    record.put("present", rs.getInt("present"));
                    records.add(record);
                }
                report.put("records", records);
            }
        }
        return report;
    }
}
