package com.attendance.dao;

import com.attendance.util.DBConnection;
import java.sql.*;
import java.util.*;

public class MarksDAO {
    
    public boolean addMarks(int studentId, int courseId, double marksObtained, String examType) throws SQLException {
        String query = "INSERT INTO marks (student_id, course_id, marks_obtained, exam_type) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setDouble(3, marksObtained);
            ps.setString(4, examType);
            return ps.executeUpdate() > 0;
        }
    }
    
    public double getStudentGPA(int studentId) throws SQLException {
        String query = "SELECT AVG(marks_obtained) as gpa FROM marks WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    double gpa = rs.getDouble("gpa");
                    return Double.isNaN(gpa) ? 0.0 : gpa;
                }
            }
        }
        return 0.0;
    }
    
    public Map<String, Object> getPerformanceReport(int courseId) throws SQLException {
        String query = "SELECT student_id, AVG(marks_obtained) as avg_marks FROM marks WHERE course_id = ? GROUP BY student_id";
        Map<String, Object> report = new HashMap<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Map<String, Object>> records = new ArrayList<>();
                while (rs.next()) {
                    Map<String, Object> record = new HashMap<>();
                    record.put("student_id", rs.getInt("student_id"));
                    record.put("avg_marks", rs.getDouble("avg_marks"));
                    records.add(record);
                }
                report.put("records", records);
            }
        }
        return report;
    }
}
