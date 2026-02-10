# LOGIN SYSTEM - COMPLETE GUIDE & TEST

## System Architecture

```
LOGIN FLOW:
1. User enters email, password, and selects role on login.html
2. JavaScript (handleLogin function) validates input
3. Sends POST request to /Student_management/LoginApiServlet
4. LoginApiServlet authenticates user against MySQL database
5. If success: Creates session and stores user data
6. If success: Redirects to respective dashboard
7. Dashboard loads and checks authentication
8. User data displayed based on role
```

## Database Users Available for Testing

### Admin Accounts
- Email: admin@studentmgmt.com
  Password: admin123
  Status: active

- Email: admin2@studentmgmt.com
  Password: admin123
  Status: active

### Teacher Accounts
- Email: teacher1@college.com
  Password: 123
  Status: active

- Email: teacher2@college.com
  Password: 123
  Status: active

- Email: teacher3@college.com
  Password: 123
  Status: active

### Student Accounts
- Email: rahul@gmail.com
  Password: 123456
  Status: active

- Email: amit@student.com
  Password: 123456
  Status: active

- Email: rohit@student.com
  Password: 123456
  Status: active

- Email: sachin@student.com
  Password: 123456
  Status: active

- Email: kevin@student.com
  Password: 123456
  Status: active

- Email: neha@student.com
  Password: 123456
  Status: active

- Email: pooja@student.com
  Password: 123456
  Status: active

- Email: ankit@student.com
  Password: 123456
  Status: active

- Email: jay@student.com
  Password: 123456
  Status: active

- Email: milan@student.com
  Password: 123456
  Status: active

## How to Test Login

### Step 1: Access Login Page
```
URL: http://localhost:8080/Student_management/login.html
```

### Step 2: Login as Student
1. Enter email: rahul@gmail.com
2. Enter password: 123456
3. Select role: Student
4. Click "Sign In"
5. Should redirect to: student-dashboard.html

### Step 3: Login as Teacher
1. Enter email: teacher1@college.com
2. Enter password: 123
3. Select role: Teacher
4. Click "Sign In"
5. Should redirect to: teacher-dashboard.html

### Step 4: Login as Admin
1. Enter email: admin@studentmgmt.com
2. Enter password: admin123
3. Select role: Admin
4. Click "Sign In"
5. Should redirect to: admin-dashboard.html

## System Components

### Frontend Files
- WebContent/login.html → Login page with form
- WebContent/js/auth.js → Original authentication handler
- WebContent/student-dashboard.html → Student view
- WebContent/teacher-dashboard.html → Teacher view
- WebContent/admin-dashboard.html → Admin view

### Backend Files
- src/main/java/com/attendance/servlet/LoginApiServlet.java
  → Handles login POST requests
  → Validates email, password, role
  → Authenticates against database
  → Creates session
  → Returns JSON response

- src/main/java/com/attendance/dao/UserDAO.java
  → authenticateUser() method
  → Queries users table by email and role
  → Verifies password
  → Returns User object

- src/main/java/com/attendance/util/DBConnection.java
  → Manages MySQL connections
  → Connects to attendance_db database

### Database
- Table: users
- Contains: user_id, email, password, name, role, status
- All test users are active

## Expected Login Response

### Success Response (HTTP 200)
```json
{
  "status": "success",
  "message": "Login successful",
  "data": {
    "success": true,
    "userId": 4,
    "role": "student"
  }
}
```

### Error Response (HTTP 200)
```json
{
  "status": "error",
  "message": "Invalid credentials or account inactive"
}
```

## What Happens After Successful Login

1. Session created with:
   - userId
   - userRole
   - userEmail

2. SessionStorage updated in browser

3. User redirected to:
   - Admin Role → admin-dashboard.html
   - Teacher Role → teacher-dashboard.html
   - Student Role → student-dashboard.html

4. Dashboard loads and:
   - Checks authentication via checkAuthentication()
   - Displays user-specific content
   - Loads user's data

## Troubleshooting

### Issue: "Invalid credentials or account inactive"
**Solutions:**
- Verify email is correct (case-sensitive)
- Verify password matches exactly
- Check that role selection matches user's database role
- Confirm user status is "active" in database (use DisplayUsers.java)

### Issue: Login page not loading
**Solutions:**
- Ensure Tomcat is running: netstat -ano | findstr ":8080"
- Check URL: http://localhost:8080/Student_management/login.html
- Clear browser cache

### Issue: Dashboard not loading after login
**Solutions:**
- Check browser console for JavaScript errors
- Verify session is created (check sessionStorage in DevTools)
- Ensure dashboard HTML files exist in WebContent/

### Issue: LoginApiServlet not responding
**Solutions:**
- Verify classes compiled to WEB-INF/classes/
- Check Tomcat logs: C:\tomcat9\logs\catalina.out
- Restart Tomcat service

## Quick Test Commands

### Display all users from database
```
cd c:\tomcat9\webapps\Student_management
java -cp "WEB-INF\lib\mysql-connector-j-9.5.0\mysql-connector-j-9.5.0.jar;." DisplayUsers
```

### Compile login components
```
javac -encoding UTF-8 -cp "c:\tomcat9\lib\servlet-api.jar;WEB-INF\lib\mysql-connector-j-9.5.0\mysql-connector-j-9.5.0.jar" ^
  -d "WEB-INF\classes" -sourcepath "src\main\java" ^
  "src\main\java\com\attendance\servlet\LoginApiServlet.java"
```

## Security Notes

⚠️ **Warning:** This is a development system
- Passwords stored in plain text (not production-safe)
- No HTTPS/SSL encryption
- Session timeout: 30 minutes

## Next Steps

After successful login testing:
1. Test dashboard functionality
2. Verify attendance tracking
3. Test performance analytics
4. Check batch/course management
5. Test logout functionality

---
Generated: February 7, 2026
System: Student Management - Attendance & Performance Tracker
