@echo off
REM ============================================================================
REM LOGIN SYSTEM TEST SCRIPT
REM ============================================================================
REM This script tests the login functionality of the Student Management System

echo.
echo ============================================================================
echo STUDENT MANAGEMENT SYSTEM - LOGIN TEST
echo ============================================================================
echo.

REM Check if Tomcat is running
echo [*] Checking if Tomcat is running on port 8080...
netstat -ano | findstr ":8080" >nul
if %errorlevel% neq 0 (
    echo [X] Tomcat is NOT running on port 8080
    echo Please start Tomcat first: C:\tomcat9\bin\startup.bat
    exit /b 1
) else (
    echo [OK] Tomcat is running
)

echo.
echo ============================================================================
echo TEST STATUS
echo ============================================================================
echo.
echo System Status: READY FOR TESTING
echo Database: attendance_db (MySQL)
echo Application: Student_management
echo Base URL: http://localhost:8080/Student_management/
echo.

echo ============================================================================
echo QUICK START - LOGIN TESTING
echo ============================================================================
echo.
echo 1. Open your browser and go to:
echo    http://localhost:8080/Student_management/login.html
echo.
echo 2. Test as STUDENT:
echo    Email: rahul@gmail.com
echo    Password: 123456
echo    Role: Student
echo    Expected: Opens student-dashboard.html
echo.
echo 3. Test as TEACHER:
echo    Email: teacher1@college.com
echo    Password: 123
echo    Role: Teacher
echo    Expected: Opens teacher-dashboard.html
echo.
echo 4. Test as ADMIN:
echo    Email: admin@studentmgmt.com
echo    Password: admin123
echo    Role: Admin
echo    Expected: Opens admin-dashboard.html
echo.

echo ============================================================================
echo BACKEND API ENDPOINT
echo ============================================================================
echo.
echo POST: http://localhost:8080/Student_management/LoginApiServlet
echo.
echo Request Format (Form Data):
echo   - email: [user email]
echo   - password: [user password]
echo   - role: [admin|teacher|student]
echo.
echo Response Format (JSON):
echo   Success: {"success":true,"message":"..","userId":X,"role":"..."}
echo   Error:   {"success":false,"message":"..."}
echo.

echo ============================================================================
echo FILE LOCATIONS
echo ============================================================================
echo.
echo Frontend:
echo   - Login Page: WebContent\login.html
echo   - JS Handler: WebContent\js\auth.js
echo   - Dashboards:
echo     * WebContent\student-dashboard.html
echo     * WebContent\teacher-dashboard.html
echo     * WebContent\admin-dashboard.html
echo.
echo Backend:
echo   - Servlet: src\main\java\com\attendance\servlet\LoginApiServlet.java
echo   - DAO: src\main\java\com\attendance\dao\UserDAO.java
echo   - Model: src\main\java\com\attendance\model\User.java
echo.
echo Database:
echo   - Schema: database\schema.sql
echo   - Table: attendance_db.users
echo.

echo ============================================================================
echo TROUBLESHOOTING
echo ============================================================================
echo.
echo If login fails:
echo   1. Check database connection via DisplayUsers.java
echo   2. Verify credentials in database
echo   3. Check browser console (F12 - Console tab)
echo   4. Look at Tomcat logs: C:\tomcat9\logs\catalina.out
echo.
echo If dashboard doesn't load:
echo   1. Check session storage (F12 - Application - Session Storage)
echo   2. Verify HTML file exists in WebContent\
echo   3. Clear browser cache
echo   4. Try different browser or incognito mode
echo.

echo ============================================================================
echo NEXT STEPS
echo ============================================================================
echo.
echo 1. Navigate to: http://localhost:8080/Student_management/login.html
echo 2. Select your role (Student/Teacher/Admin)
echo 3. Enter credentials from the list above
echo 4. Click "Sign In"
echo 5. You should be redirected to your dashboard
echo.
echo For detailed information, see: LOGIN_GUIDE.md
echo.
echo ============================================================================
REM End of script
