package com.attendance.dao;

import com.attendance.util.DBConnection;
import java.sql.*;
import java.util.*;

public class BatchDAO {
    
    public List<Map<String, Object>> getAllBatches() throws SQLException {
        String query = "SELECT batch_id, batch_name, semester FROM batches";
        List<Map<String, Object>> batches = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Map<String, Object> batch = new HashMap<>();
                batch.put("batch_id", rs.getInt("batch_id"));
                batch.put("batch_name", rs.getString("batch_name"));
                batch.put("semester", rs.getInt("semester"));
                batches.add(batch);
            }
        }
        return batches;
    }
    
    public boolean addBatch(String batchName, int semester, int userId) throws SQLException {
        String query = "INSERT INTO batches (batch_name, semester, created_by) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, batchName);
            ps.setInt(2, semester);
            ps.setInt(3, userId);
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean deleteBatch(int batchId) throws SQLException {
        String query = "DELETE FROM batches WHERE batch_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, batchId);
            return ps.executeUpdate() > 0;
        }
    }
}
