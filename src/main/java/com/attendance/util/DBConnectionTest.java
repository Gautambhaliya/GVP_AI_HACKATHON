package com.attendance.util;

import java.sql.*;

/**
 * Database Connection Test Utility
 * Use this class to verify MySQL database connectivity
 */
public class DBConnectionTest {
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("MySQL Database Connection Test");
        System.out.println("========================================\n");
        
        // Test 1: Driver Loading
        testDriverLoading();
        
        // Test 2: Connection Establishment
        testConnection();
        
        // Test 3: Database Queries
        testQueries();
        
        System.out.println("\n========================================");
        System.out.println("Test Complete");
        System.out.println("========================================");
    }
    
    /**
     * Test if MySQL JDBC driver is loaded
     */
    private static void testDriverLoading() {
        System.out.println("TEST 1: Driver Loading");
        System.out.println("----------------------------------------");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✓ MySQL JDBC Driver loaded successfully");
            System.out.println("  Driver: com.mysql.cj.jdbc.Driver\n");
        } catch (ClassNotFoundException e) {
            System.out.println("✗ FAILED: MySQL JDBC Driver not found");
            System.out.println("  Error: " + e.getMessage());
            System.out.println("  Solution: Add mysql-connector-java-8.0.33.jar to WebContent/WEB-INF/lib/\n");
        }
    }
    
    /**
     * Test database connection
     */
    private static void testConnection() {
        System.out.println("TEST 2: Database Connection");
        System.out.println("----------------------------------------");
        
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            System.out.println("✓ Successfully connected to MySQL database");
            System.out.println("  Host: localhost:3306");
            System.out.println("  Database: attendance_db");
            System.out.println("  User: root\n");
        } catch (SQLException e) {
            System.out.println("✗ FAILED: Could not connect to database");
            System.out.println("  Error: " + e.getMessage());
            System.out.println("  SQL State: " + e.getSQLState());
            System.out.println("  Error Code: " + e.getErrorCode());
            
            // Provide solutions based on error
            if (e.getMessage().contains("Access denied")) {
                System.out.println("  Solution: Check MySQL username and password in DBConnection.java");
            } else if (e.getMessage().contains("Unknown database")) {
                System.out.println("  Solution: Create database using: mysql -u root -p < database\\schema.sql");
            } else if (e.getMessage().contains("connection refused")) {
                System.out.println("  Solution: Start MySQL server (net start MySQL80)");
            }
            System.out.println();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.out.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }
    
    /**
     * Test database queries
     */
    private static void testQueries() {
        System.out.println("TEST 3: Database Queries");
        System.out.println("----------------------------------------");
        
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            
            // Test table existence
            System.out.println("Checking tables...");
            String[] tables = {"users", "students", "batches", "courses", "attendance", "marks", "performance_summary"};
            
            DatabaseMetaData metadata = conn.getMetaData();
            ResultSet tables_rs = metadata.getTables(null, null, "%", new String[]{"TABLE"});
            
            java.util.Set<String> existingTables = new java.util.HashSet<>();
            while (tables_rs.next()) {
                existingTables.add(tables_rs.getString("TABLE_NAME"));
            }
            tables_rs.close();
            
            for (String table : tables) {
                if (existingTables.contains(table)) {
                    System.out.println("  ✓ Table '" + table + "' exists");
                } else {
                    System.out.println("  ✗ Table '" + table + "' NOT found");
                }
            }
            
            // Test user count
            System.out.println("\nQuerying data...");
            String query = "SELECT COUNT(*) as user_count FROM users";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(query)) {
                if (rs.next()) {
                    int count = rs.getInt("user_count");
                    System.out.println("  ✓ Users table has " + count + " record(s)");
                }
            }
            
            System.out.println("\n✓ All database queries executed successfully\n");
            
        } catch (SQLException e) {
            System.out.println("✗ FAILED: Error executing queries");
            System.out.println("  Error: " + e.getMessage() + "\n");
        } finally {
            DBConnection.closeConnection(conn);
        }
    }
}
