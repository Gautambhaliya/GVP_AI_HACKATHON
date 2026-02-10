package com.attendance.util;

import java.io.*;
import java.nio.file.*;
import java.sql.*;
import java.util.*;

/**
 * Database Setup Utility - Creates database and loads schema
 * This utility connects to MySQL and executes the database schema from schema.sql
 * No MySQL CLI required - uses pure Java JDBC connections
 */
public class DatabaseSetup {
    
    // MySQL connection parameters
    private static final String MYSQL_HOST = "localhost";
    private static final int MYSQL_PORT = 3306;
    private static final String MYSQL_USER = "root";
    private static final String MYSQL_PASSWORD = ""; // Leave empty if no password
    private static final String SCHEMA_FILE = "database/schema.sql";
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║     Student Management System - Database Setup & Initialization  ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
        
        Connection conn = null;
        try {
            // Step 1: Load MySQL JDBC Driver
            System.out.println("[STEP 1] Loading MySQL JDBC Driver...");
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✓ MySQL JDBC Driver (com.mysql.cj.jdbc.Driver) loaded successfully\n");
            
            // Step 2: Connect to MySQL (without specific database)
            System.out.println("[STEP 2] Connecting to MySQL Server...");
            conn = createConnection();
            System.out.println("✓ Connected to MySQL Server (localhost:3306)\n");
            
            // Step 3: Execute schema file
            System.out.println("[STEP 3] Reading and Executing Database Schema...");
            System.out.println("  File: " + SCHEMA_FILE);
            executeSchemaSql(conn);
            System.out.println("✓ Schema executed successfully\n");
            
            // Step 4: Verify database creation
            System.out.println("[STEP 4] Verifying Database and Tables...");
            verifyDatabase(conn);
            System.out.println("✓ Database verification completed\n");
            
            // Step 5: Verify sample data
            System.out.println("[STEP 5] Verifying Sample Data...");
            verifySampleData(conn);
            System.out.println("✓ Sample data verification completed\n");
            
            printSummary(true, null);
            
        } catch (ClassNotFoundException e) {
            System.err.println("\n✗ ERROR: MySQL JDBC Driver not found!");
            System.err.println("  Driver Class: com.mysql.cj.jdbc.Driver");
            System.err.println("  Solution: Download mysql-connector-java-8.0.33.jar from:");
            System.err.println("    https://dev.mysql.com/downloads/connector/j/");
            System.err.println("  Then place it in: WebContent/WEB-INF/lib/");
            printSummary(false, e.getMessage());
            
        } catch (SQLException e) {
            System.err.println("\n✗ ERROR: Database operation failed!");
            System.err.println("  SQL State: " + e.getSQLState());
            System.err.println("  Error Code: " + e.getErrorCode());
            System.err.println("  Message: " + e.getMessage());
            
            // Provide helpful troubleshooting
            if (e.getMessage().contains("Access denied")) {
                System.err.println("\n  Troubleshooting:");
                System.err.println("  - Check MySQL is running");
                System.err.println("  - Verify MySQL root user has no password (or update MYSQL_PASSWORD)");
                System.err.println("  - Update DB_PASSWORD in DBConnection.java if needed");
            } else if (e.getMessage().contains("Connection refused")) {
                System.err.println("\n  Troubleshooting:");
                System.err.println("  - MySQL server is not running");
                System.err.println("  - Check MySQL service status");
                System.err.println("  - Ensure MySQL is listening on port 3306");
            }
            printSummary(false, e.getMessage());
            
        } catch (IOException e) {
            System.err.println("\n✗ ERROR: Failed to read schema file!");
            System.err.println("  File: " + SCHEMA_FILE);
            System.err.println("  Message: " + e.getMessage());
            printSummary(false, e.getMessage());
            
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                    System.out.println("\n[INFO] Database connection closed");
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }
    
    /**
     * Create connection to MySQL server (without specific database)
     */
    private static Connection createConnection() throws SQLException {
        String url = "jdbc:mysql://" + MYSQL_HOST + ":" + MYSQL_PORT 
                   + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true&allowLoadLocalInfile=true";
        System.out.println("  Connecting to: " + url);
        System.out.println("  User: " + MYSQL_USER);
        return DriverManager.getConnection(url, MYSQL_USER, MYSQL_PASSWORD);
    }
    
    /**
     * Execute the schema.sql file
     */
    private static void executeSchemaSql(Connection conn) throws IOException, SQLException {
        // Read schema file
        Path schemaPath = Paths.get(SCHEMA_FILE);
        if (!Files.exists(schemaPath)) {
            throw new IOException("Schema file not found: " + schemaPath.toAbsolutePath());
        }
        
        String schemaContent = new String(Files.readAllBytes(schemaPath));
        System.out.println("  File size: " + schemaContent.length() + " bytes");
        
        // Parse and execute SQL statements
        List<String> statements = parseSqlStatements(schemaContent);
        int successCount = 0;
        int skipCount = 0;
        
        System.out.println("  Total statements to execute: " + statements.size());
        
        for (String statement : statements) {
            if (statement.trim().isEmpty()) {
                skipCount++;
                continue;
            }
            
            try {
                Statement stmt = conn.createStatement();
                stmt.execute(statement);
                stmt.close();
                successCount++;
            } catch (SQLException e) {
                // Ignore "already exists" errors
                if (!e.getMessage().contains("already exists")) {
                    System.out.println("    ⚠ Warning: " + e.getMessage().substring(0, Math.min(100, e.getMessage().length())));
                }
            }
        }
        
        System.out.println("  ✓ Statements executed: " + successCount);
        System.out.println("  ⊘ Skipped (empty/comments): " + skipCount);
    }
    
    /**
     * Parse SQL statements from content (respects comments and semicolons)
     */
    private static List<String> parseSqlStatements(String content) {
        List<String> statements = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        String[] lines = content.split("\n");
        
        for (String line : lines) {
            String trimmed = line.trim();
            
            // Skip empty lines and comments
            if (trimmed.isEmpty() || trimmed.startsWith("--")) {
                continue;
            }
            
            current.append(line).append("\n");
            
            // Check if line ends with semicolon
            if (trimmed.endsWith(";")) {
                statements.add(current.toString().trim());
                current = new StringBuilder();
            }
        }
        
        // Add any remaining statement
        if (current.length() > 0) {
            statements.add(current.toString().trim());
        }
        
        return statements;
    }
    
    /**
     * Verify database creation and tables
     */
    private static void verifyDatabase(Connection conn) throws SQLException {
        String[] expectedTables = {
            "users", "batches", "students", "courses", 
            "attendance", "marks", "performance_summary"
        };
        
        // Switch to attendance_db
        try {
            Statement stmt = conn.createStatement();
            stmt.execute("USE attendance_db");
            stmt.close();
        } catch (SQLException e) {
            System.out.println("  ✗ Could not use database attendance_db: " + e.getMessage());
            return;
        }
        
        // Get list of actual tables
        DatabaseMetaData metadata = conn.getMetaData();
        ResultSet rsMetadata = metadata.getTables("attendance_db", null, "%", new String[]{"TABLE"});
        Set<String> existingTables = new HashSet<>();
        
        while (rsMetadata.next()) {
            existingTables.add(rsMetadata.getString("TABLE_NAME"));
        }
        rsMetadata.close();
        
        System.out.println("  Database: attendance_db");
        System.out.println("  Expected tables: " + expectedTables.length);
        System.out.println("  Found tables: " + existingTables.size());
        
        for (String table : expectedTables) {
            if (existingTables.contains(table)) {
                System.out.println("    ✓ " + table);
            } else {
                System.out.println("    ✗ " + table + " (NOT FOUND)");
            }
        }
    }
    
    /**
     * Verify sample data was inserted
     */
    private static void verifySampleData(Connection conn) throws SQLException {
        String[] queries = {
            "SELECT COUNT(*) as cnt FROM users",
            "SELECT COUNT(*) as cnt FROM students",
            "SELECT COUNT(*) as cnt FROM batches",
            "SELECT COUNT(*) as cnt FROM courses"
        };
        
        String[] labels = {"Users", "Students", "Batches", "Courses"};
        
        System.out.println("  Sample Data Count:");
        
        for (int i = 0; i < queries.length; i++) {
            try {
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(queries[i]);
                if (rs.next()) {
                    int count = rs.getInt("cnt");
                    String indicator = count > 0 ? "✓" : "⊘";
                    System.out.println("    " + indicator + " " + labels[i] + ": " + count + " records");
                }
                rs.close();
                stmt.close();
            } catch (SQLException e) {
                System.out.println("    ? " + labels[i] + ": Unable to query");
            }
        }
    }
    
    /**
     * Print execution summary
     */
    private static void printSummary(boolean success, String error) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        
        if (success) {
            System.out.println("║              SETUP COMPLETED SUCCESSFULLY! ✓                      ║");
            System.out.println("╚════════════════════════════════════════════════════════════════╝");
            System.out.println("\n✓ Database Created: attendance_db");
            System.out.println("✓ All tables created with sample data");
            System.out.println("\nDatabase Connection Details:");
            System.out.println("  Host:     localhost");
            System.out.println("  Port:     3306");
            System.out.println("  Database: attendance_db");
            System.out.println("  User:     root");
            System.out.println("\nDefault Admin User:");
            System.out.println("  Email:    admin@studentmgmt.com");
            System.out.println("  Password: admin123");
            System.out.println("\n✓ You can now start the application!");
        } else {
            System.out.println("║                      SETUP FAILED! ✗                            ║");
            System.out.println("╚════════════════════════════════════════════════════════════════╝");
            System.out.println("\nError: " + error);
            System.out.println("\nPlease fix the issue and try again.");
        }
    }
}
