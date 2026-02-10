@echo off
REM =====================================================
REM Student Management System - MySQL Setup Script
REM =====================================================

echo.
echo ===== MySQL Database Setup Script =====
echo.

REM Check if WebContent\WEB-INF\lib exists
if not exist "WebContent\WEB-INF\lib" (
    echo Creating WebContent\WEB-INF\lib directory...
    mkdir "WebContent\WEB-INF\lib"
)

REM Check if the MySQL driver already exists
if exist "WebContent\WEB-INF\lib\mysql-connector-java-8.0.33.jar" (
    echo ✓ MySQL JDBC driver already exists
) else (
    echo Downloading MySQL JDBC Driver...
    echo Note: You need to download this manually from:
    echo https://dev.mysql.com/downloads/connector/j/
    echo.
    echo Or use this PowerShell command to download:
    echo.
    echo powershell -Command "(New-Object Net.WebClient).DownloadFile('https://dev.mysql.com/get/Downloads/Connector-J/mysql-connector-java-8.0.33.jar', 'WebContent\WEB-INF\lib\mysql-connector-java-8.0.33.jar')"
    echo.
    pause
)

echo.
echo ===== Step 2: Database Configuration =====
echo.
echo MySQL Configuration:
echo - Host: localhost
echo - Port: 3306
echo - Database: attendance_db
echo - User: root
echo - Password: (empty by default)
echo.
echo If your MySQL setup is different, update DBConnection.java
echo.

REM Check if MySQL is running
echo Checking if MySQL is running...
mysql -u root -e "SELECT 1" >nul 2>&1
if errorlevel 1 (
    echo.
    echo WARNING: Could not connect to MySQL
    echo Please ensure MySQL is running and accessible
    echo.
    echo To start MySQL on Windows:
    echo   net start MySQL80
    echo.
    pause
) else (
    echo ✓ MySQL connection successful
    echo.
    echo Do you want to create the database now? (Y/N)
    set /p choice="Enter your choice: "
    if /i "%choice%"=="Y" (
        echo.
        echo Creating database and tables...
        mysql -u root < database\schema.sql
        if errorlevel 0 (
            echo ✓ Database created successfully
        ) else (
            echo ✗ Error creating database
        )
    )
)

echo.
echo ===== Step 3: Compiling Java Project =====
echo.
echo Do you want to compile the project now? (Y/N)
set /p choice="Enter your choice: "
if /i "%choice%"=="Y" (
    call compile.bat
)

echo.
echo ===== Setup Complete =====
echo.
echo Next Steps:
echo 1. Deploy to Tomcat
echo 2. Start Tomcat server
echo 3. Access application at: http://localhost:8080/Student_management/
echo.
echo Default Admin Credentials:
echo - Email: admin@studentmgmt.com
echo - Password: admin123
echo.
pause
