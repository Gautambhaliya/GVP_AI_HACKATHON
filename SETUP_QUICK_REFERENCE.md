# MySQL Database Connection Setup - Quick Reference

## What Was Updated

### 1. **DBConnection.java** - Enhanced with:
   - Updated MySQL driver: `com.mysql.cj.jdbc.Driver` (instead of old `com.mysql.jdbc.Driver`)
   - Correct database name: `attendance_db` (instead of `student_management`)
   - Better error messages for debugging
   - Additional utility methods: `closeStatement()`, `closeResultSet()`
   - Proper SSL and timezone settings in connection URL

### 2. **compile.bat** - Updated:
   - Added MySQL JDBC driver to classpath for compilation
   - Path: `WebContent\WEB-INF\lib\mysql-connector-java-8.0.33.jar`

### 3. **DBConnectionTest.java** - New Test Class:
   - Verify MySQL driver is loaded
   - Test database connection
   - Check if required tables exist
   - Query sample data

## Setup Checklist

- [ ] **Step 1:** Download MySQL JDBC Driver
  - Download: `mysql-connector-java-8.0.33.jar`
  - Place in: `WebContent\WEB-INF\lib\`
  - Source: https://dev.mysql.com/downloads/connector/j/

- [ ] **Step 2:** Ensure MySQL Server is Running
  - Windows: `net start MySQL80`
  - Check if accessible: `mysql -u root -p`

- [ ] **Step 3:** Create Database and Tables
  ```bash
  mysql -u root -p < database\schema.sql
  ```
  
- [ ] **Step 4:** Update Database Credentials (if needed)
  - File: `src/main/java/com/attendance/util/DBConnection.java`
  - Lines: 9-11 (if not using default root user)

- [ ] **Step 5:** Compile the Project
  ```bash
  compile.bat
  ```

- [ ] **Step 6:** Test Connection
  ```bash
  cd build\classes
  java com.attendance.util.DBConnectionTest
  ```

## Connection String Details

```
jdbc:mysql://localhost:3306/attendance_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
```

| Parameter | Value | Purpose |
|-----------|-------|---------|
| Host | localhost | MySQL server address |
| Port | 3306 | MySQL default port |
| Database | attendance_db | Database name |
| useSSL | false | Disable SSL (development) |
| serverTimezone | UTC | Set timezone |
| allowPublicKeyRetrieval | true | Allow public key auth |

## Common Connection Issues & Solutions

| Error | Cause | Solution |
|-------|-------|----------|
| `MySQL JDBC Driver not found` | JAR not in classpath | Add JAR to `WebContent/WEB-INF/lib/` |
| `Access denied for user 'root'` | Wrong password | Update `DB_PASSWORD` in DBConnection.java |
| `Unknown database 'attendance_db'` | Database not created | Run `mysql -u root -p < database\schema.sql` |
| `Connection refused` | MySQL not running | Start MySQL: `net start MySQL80` |
| `Unknown character set 'utf8mb4'` | Driver issue | Use MySQL 5.7.7+ with latest JDBC driver |

## Files Modified/Created

```
Student_management/
├── src/main/java/com/attendance/util/
│   ├── DBConnection.java          ✓ UPDATED (enhanced)
│   └── DBConnectionTest.java        ✓ CREATED (test utility)
├── compile.bat                      ✓ UPDATED (added MySQL driver to classpath)
├── setup_mysql.bat                  ✓ CREATED (interactive setup script)
├── DATABASE_SETUP.md                ✓ CREATED (detailed setup guide)
└── WebContent/WEB-INF/lib/
    └── [MySQL JDBC driver goes here]
```

## How It Works

1. **Application starts** → `DBConnection` static block loads MySQL driver
2. **DAO classes call `DBConnection.getConnection()`** → Returns a `Connection` object
3. **Connection used to execute queries** → PreparedStatements execute SQL
4. **Connection closed** → Resources released via try-catch or `closeConnection()`

## Default Database Credentials

| Setting | Value |
|---------|-------|
| Username | root |
| Password | (empty) |
| Host | localhost |
| Port | 3306 |
| Database | attendance_db |

*Change `DB_PASSWORD` in DBConnection.java if your MySQL has a password*

## Testing Steps

### 1. Verify MySQL is Running
```bash
mysql -u root -p
# Should connect successfully
```

### 2. Verify Database Exists
```bash
mysql -u root -p attendance_db
SHOW TABLES;
# Should show 7 tables
```

### 3. Run Connection Test
```bash
cd build\classes
java com.attendance.util.DBConnectionTest
# Should show ✓ for all tests
```

### 4. Check Tomcat Logs
```
C:\tomcat9\logs\catalina.log
```
Look for: `MySQL JDBC Driver loaded successfully` and `Database connection established successfully`

## Deployment Reminder

After compiling, ensure:
1. ✓ `WebContent/WEB-INF/lib/` has MySQL JDBC JAR
2. ✓ Tomcat has read access to the application folder
3. ✓ MySQL server is accessible from Tomcat
4. ✓ Database `attendance_db` exists with all tables

## Additional Notes

- The connection pool is not implemented (single connection per request)
- For production, consider adding HikariCP or Apache DBCP for connection pooling
- All database operations use prepared statements to prevent SQL injection
- Connection errors are logged to Tomcat logs with detailed error messages
