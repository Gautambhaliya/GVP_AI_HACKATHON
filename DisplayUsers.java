import java.sql.*;

public class DisplayUsers {
    
    public static void main(String[] args) {
        // MySQL Configuration
        String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
        String DB_URL = "jdbc:mysql://localhost:3306/attendance_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        String DB_USER = "root";
        String DB_PASSWORD = "";
        
        try {
            // Load MySQL JDBC Driver
            Class.forName(DB_DRIVER);
            System.out.println("[OK] MySQL JDBC Driver loaded successfully\n");
            
            // Establish connection
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("[OK] Database connection established\n");
            
            // SQL Query to fetch all users
            String query = "SELECT user_id, email, password, name, role, status, created_at, updated_at FROM users";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            // Display table header
            System.out.println("========================================================================================================================================================================");
            System.out.println(String.format("%-8s %-30s %-27s %-22s %-8s %-9s %-19s %-19s", 
                "USER_ID", "EMAIL", "PASSWORD", "NAME", "ROLE", "STATUS", "CREATED_AT", "UPDATED_AT"));
            System.out.println("========================================================================================================================================================================");
            
            boolean hasRecords = false;
            // Display records
            while (rs.next()) {
                hasRecords = true;
                int userId = rs.getInt("user_id");
                String email = rs.getString("email");
                String password = rs.getString("password");
                String name = rs.getString("name");
                String role = rs.getString("role");
                String status = rs.getString("status");
                Timestamp createdAt = rs.getTimestamp("created_at");
                Timestamp updatedAt = rs.getTimestamp("updated_at");
                
                System.out.printf("%-8d %-30s %-27s %-22s %-8s %-9s %-19s %-19s%n",
                    userId, 
                    (email.length() > 30 ? email.substring(0, 27) + "..." : email),
                    (password.length() > 27 ? password.substring(0, 24) + "..." : password),
                    (name.length() > 22 ? name.substring(0, 19) + "..." : name),
                    role,
                    status,
                    createdAt != null ? createdAt.toString().substring(0, 19) : "NULL",
                    updatedAt != null ? updatedAt.toString().substring(0, 19) : "NULL"
                );
            }
            
            System.out.println("========================================================================================================================================================================");
            
            if (!hasRecords) {
                System.out.println("\n[WARNING] No records found in users table");
            } else {
                System.out.println("\n[OK] Records displayed successfully");
            }
            
            // Close resources
            rs.close();
            stmt.close();
            conn.close();
            System.out.println("[OK] Database connection closed");
            
        } catch (ClassNotFoundException e) {
            System.err.println("[ERROR] MySQL JDBC Driver not found");
            System.err.println("  Please ensure mysql-connector-j-9.5.0.jar is in the classpath");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("[ERROR] Database operation failed");
            System.err.println("  Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
