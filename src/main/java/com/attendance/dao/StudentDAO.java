package com.attendance.dao;

import com.attendance.util.DBConnection;
import java.sql.*;
import java.util.*;

public class StudentDAO {
    
    public long getTotalCount() throws SQLException {
        String query = "SELECT COUNT(*) as total FROM students";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                return rs.getLong("total");
            }
        }
        return 0;
    }
    
    public List<Map<String, Object>> getStudentsByBatch(int batchId) throws SQLException {
        String query = "SELECT student_id, user_id, roll_no, name FROM students WHERE batch_id = ?";
        List<Map<String, Object>> students = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, batchId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> student = new HashMap<>();
                    student.put("student_id", rs.getInt("student_id"));
                    student.put("user_id", rs.getInt("user_id"));
                    student.put("roll_no", rs.getString("roll_no"));
                    student.put("name", rs.getString("name"));
                    students.add(student);
                }
            }
        }
        return students;
    }
    
    public Map<String, Object> getStudentByUserId(int userId) throws SQLException {
        String query = "SELECT student_id, user_id, name FROM students WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Map<String, Object> student = new HashMap<>();
                    student.put("student_id", rs.getInt("student_id"));
                    student.put("user_id", rs.getInt("user_id"));
                    student.put("name", rs.getString("name"));
                    return student;
                }
            }
        }
        return null;
    }
    
    public boolean deleteStudent(int studentId) throws SQLException {
        String query = "DELETE FROM students WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, studentId);
            return ps.executeUpdate() > 0;
        }
    }
}
