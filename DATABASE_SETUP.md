# MySQL Database Setup Guide for Student Management System

## Prerequisites
- MySQL Server 5.7+ or 8.0+ installed and running
- Java JDK 8+ installed
- Tomcat Server configured

## Step 1: Download MySQL JDBC Driver
Download the MySQL JDBC driver and save it to `WebContent/WEB-INF/lib/`

**Latest Version (Recommended):**
- Download: `mysql-connector-java-8.0.33.jar`
- From: https://dev.mysql.com/downloads/connector/j/
- Save to: `WebContent\WEB-INF\lib\`

**Or use Command Line:**
```bash
cd c:\tomcat9\webapps\Student_management\WebContent\WEB-INF\lib
# Download using PowerShell (Windows)
powershell -Command "(New-Object Net.WebClient).DownloadFile('https://dev.mysql.com/get/Downloads/Connector-J/mysql-connector-java-8.0.33.jar', 'mysql-connector-java-8.0.33.jar')"
```

## Step 2: Create MySQL Database

1. **Connect to MySQL:**
   ```bash
   mysql -u root -p
   # Press Enter if no password is set, or enter your password
   ```

2. **Create Database and Tables:**
   ```bash
   # Copy and paste the contents of database/schema.sql
   # Or run:
   mysql -u root -p < database\schema.sql
   ```

3. **Verify Database Creation:**
   ```sql
   SHOW DATABASES;
   USE attendance_db;
   SHOW TABLES;
   ```

## Step 3: Update Database Configuration (if needed)

Edit `src/main/java/com/attendance/util/DBConnection.java` if your MySQL setup differs:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/attendance_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = ""; // Enter your password here
```

## Step 4: Compile the Project

```bash
compile.bat
```

This compiles all Java files with MySQL JDBC driver included.

## Step 5: Deploy to Tomcat

1. Copy the compiled classes and WEB-INF folder to Tomcat:
   ```bash
   copy build\classes c:\tomcat9\webapps\Student_management\WEB-INF\
   ```

2. Ensure `WebContent/WEB-INF/lib/` contains the MySQL JDBC JAR

3. Restart Tomcat service

## Step 6: Test Connection

Access the application via browser:
```
http://localhost:8080/Student_management/
```

Check Tomcat logs for connection success:
```
MySQL JDBC Driver loaded successfully
Database connection established successfully
```

## Troubleshooting

### Issue: "MySQL JDBC Driver not found"
- **Solution:** Ensure `mysql-connector-java-8.0.33.jar` is in `WebContent/WEB-INF/lib/`
- Recompile and redeploy

### Issue: "Access denied for user 'root'"
- **Solution:** Check if MySQL root password is set
- Update `DB_PASSWORD` in DBConnection.java with your password
- Ensure MySQL user has proper permissions:
  ```sql
  GRANT ALL PRIVILEGES ON attendance_db.* TO 'root'@'localhost';
  FLUSH PRIVILEGES;
  ```

### Issue: "Access denied for user 'root'@'localhost' (using password: NO)"
- **Solution:** You have a password set. Update DBConnection.java:
  ```java
  private static final String DB_PASSWORD = "your_password"; // Add your password
  ```

### Issue: "Connection refused"
- **Solution:** Ensure MySQL service is running
  ```bash
  # Windows
  net start MySQL80
  # Or access Services and start MySQL
  ```

### Issue: "Unknown database 'attendance_db'"
- **Solution:** Create the database first:
  ```bash
  mysql -u root -p < database\schema.sql
  ```

## Database Driver Information

**Driver Class:** `com.mysql.cj.jdbc.Driver`

**Connection URL Parameters:**
- `useSSL=false` - Disable SSL (for development)
- `serverTimezone=UTC` - Set timezone
- `allowPublicKeyRetrieval=true` - For standalone MySQL

## Testing Database Connection Manually

```java
// Test code to verify connection
import com.attendance.util.DBConnection;
import java.sql.Connection;

public class DBTest {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            System.out.println("✓ Database connection successful!");
            conn.close();
        } catch (Exception e) {
            System.out.println("✗ Database connection failed!");
            e.printStackTrace();
        }
    }
}
```

## Default Sample User

After database creation, the following admin user is available:
- **Email:** admin@studentmgmt.com
- **Password:** admin123
- **Role:** admin

## Java Database Connection Flow

1. **DBConnection.java** - Manages database connections
2. **DAO Classes** - Use DBConnection to perform queries
3. **Servlet Classes** - Use DAO classes to handle requests
4. **HTML/JavaScript** - Communicate with Servlets via API

The MySQL connection is managed centrally in DBConnection.java, making it easy to:
- Change database credentials in one place
- Add connection pooling in the future
- Implement proper resource cleanup

---

**For questions or issues:** Check Tomcat logs in `c:\tomcat9\logs\`
