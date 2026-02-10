@echo off
REM ===================================================
REM Automated Database Setup Script
REM Run this AFTER placing mysql-connector-java-8.0.33.jar
REM in WebContent\WEB-INF\lib\
REM ===================================================

setlocal enabledelayedexpansion

cls
echo.
echo ╔═══════════════════════════════════════════════╗
echo ║  Student Management System - Database Setup   ║
echo ╚═══════════════════════════════════════════════╝
echo.

REM Check if MySQL driver exists
if not exist "WebContent\WEB-INF\lib\mysql-connector-java-8.0.33.jar" (
    echo.
    echo ERROR: MySQL JDBC driver not found!
    echo.
    echo Please download mysql-connector-java-8.0.33.jar from:
    echo   https://dev.mysql.com/downloads/connector/j/
    echo.
    echo And place it in:
    echo   WebContent\WEB-INF\lib\
    echo.
    pause
    exit /b 1
)

echo ✓ MySQL JDBC driver found
echo.

REM Check if build\classes exists
if not exist "build\classes" (
    echo Creating build\classes directory...
    mkdir "build\classes"
)

REM Check if compiled classes exist
if not exist "build\classes\com\attendance\util\DatabaseSetup.class" (
    echo.
    echo Compiling DatabaseSetup utility...
    javac -encoding UTF-8 -d build\classes ^
        src\main\java\com\attendance\util\DBConnection.java ^
        src\main\java\com\attendance\util\DatabaseSetup.java
    
    if errorlevel 1 (
        echo.
        echo ERROR: Compilation failed!
        pause
        exit /b 1
    )
    echo ✓ Compilation successful
)

echo.
echo Running DatabaseSetup utility...
echo ═════════════════════════════════════════════════
echo.

REM Run the DatabaseSetup utility
java -cp "build\classes;WebContent\WEB-INF\lib\mysql-connector-java-8.0.33.jar" ^
    com.attendance.util.DatabaseSetup

if errorlevel 1 (
    echo.
    echo ERROR: Database setup failed!
    echo.
    echo Troubleshooting:
    echo 1. Ensure MySQL is running
    echo 2. Verify MySQL root user credentials
    echo 3. Check firewall settings
    echo.
    pause
    exit /b 1
)

echo.
echo ═════════════════════════════════════════════════
echo.
echo ✓ Database setup completed successfully!
echo.
echo Next steps:
echo 1. Deploy application to Tomcat
echo 2. Start Tomcat service
echo 3. Access: http://localhost:8080/Student_management/
echo.
echo Default Admin Credentials:
echo   Email: admin@studentmgmt.com
echo   Password: admin123
echo.
pause

endlocal
