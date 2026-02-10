# STUDENT LOGIN TEST - QUICK START GUIDE

## 🎯 Test Objective
Login as a student and verify the dashboard displays student information from the database.

---

## 📋 Step-by-Step Instructions

### Step 1: View Login Page
**✅ DONE** - Login page is now open at: 
```
http://localhost:8080/Student_management/login.html
```

### Step 2: Fill Login Form
```
┌─────────────────────────────────┐
│  STUDENT MANAGEMENT SYSTEM      │
│  Login Page                     │
├─────────────────────────────────┤
│                                 │
│  Email Address:                 │
│  [rahul@student.com           ] │
│                                 │
│  Password:                      │
│  [123                         ] │
│                                 │
│  Role:                          │
│  [Student ▼ ]                   │
│                                 │
│         [Login] [Register]      │
│                                 │
└─────────────────────────────────┘
```

### Step 3: Click Login Button
**Backend Process:**
```
Frontend (auth.js)
  ├─ Validate input
  ├─ Send POST to LoginApiServlet
  │
Servlet (LoginApiServlet)
  ├─ Receive: email, password, role
  ├─ Validate format
  ├─ Query UserDAO
  │
DAO (UserDAO.authenticateUser)
  ├─ Execute SQL: SELECT * FROM users WHERE email=? AND role=?
  ├─ Get result from MySQL
  ├─ Compare password
  ├─ Return User object
  │
Servlet
  ├─ Create HttpSession
  ├─ Set: userId=11, role=student, name=Rahul Patel
  ├─ Return: {status: 'success', data: {userId:11, role:'student'}}
  │
Frontend (auth.js)
  └─ Redirect to: student-dashboard.html
```

### Step 4: Dashboard Loads
```
┌────────────────────────────────────────────────────┐
│  Student Dashboard                         [Logout] │
│  Welcome, Rahul Patel! 👋                         │
├────────────────────────────────────────────────────┤
│  [Overview] [Attendance] [Results] [Schedule]     │
├────────────────────────────────────────────────────┤
│                                                    │
│  📊 YOUR STATISTICS                               │
│                                                    │
│  ┌──────────────┐  ┌──────────────┐              │
│  │ Attendance   │  │ CGPA         │              │
│  │ 📊          │  │ 📈          │              │
│  │ 0.0%        │  │ 0.00        │              │
│  └──────────────┘  └──────────────┘              │
│                                                    │
│  ┌──────────────┐  ┌──────────────┐              │
│  │ Courses      │  │ Tasks        │              │
│  │ 📚          │  │ ✓           │              │
│  │ 3           │  │ 0           │              │
│  └──────────────┘  └──────────────┘              │
│                                                    │
│  👤 PROFILE INFO                                  │
│                                                    │
│  • Name: Rahul Patel                              │
│  • Roll No: R001                                  │
│  • Batch: BCA-SEM-3-A                             │
│  • Email: rahul@student.com                       │
│  • Status: ✅ Active                              │
│                                                    │
└────────────────────────────────────────────────────┘
```

---

## 🔐 Test Credentials (All Sample Students)

Choose any ONE to login:

| Email | Password | Name |
|-------|----------|------|
| **rahul@student.com** | 123 | Rahul Patel |
| priya@student.com | 123 | Priya Singh |
| aditya@student.com | 123 | Aditya Kumar |
| deepak@student.com | 123 | Deepak Sharma |
| anjali@student.com | 123 | Anjali Verma |
| neha@student.com | 123 | Neha Gupta |
| rohan@student.com | 123 | Rohan Joshi |
| isha@student.com | 123 | Isha Rao |
| vikram@student.com | 123 | Vikram Singh |
| suhana@student.com | 123 | Suhana Khan |

---

## ✨ What Success Looks Like

### ✅ Successful Login Indicators

1. **Page Redirects**
   - From: `login.html`
   - To: `student-dashboard.html`
   - Time: Instant (0.5-1 second)

2. **Header Shows Student Name**
   - "Welcome, Rahul Patel!"
   - Personalized greeting with student's actual name from database

3. **Dashboard Statistics Loaded**
   - Attendance percentage calculated
   - CGPA/GPA displayed
   - Course count shown
   - All from live database queries

4. **Navigation Works**
   - Click tabs to switch sections
   - Data loads via AJAX fetch
   - Logout button functional

5. **Browser Console (F12) Shows**
   ```javascript
   // sessionStorage contains:
   userId: "11"
   userRole: "student"
   ```

### ❌ If Login Fails

**Error Message** might show:
- "Invalid email format" → Check email spelling
- "Invalid password" → Password should be: `123`
- "Invalid credentials" → Email/password don't match DB
- "Account inactive" → Student status is not active in DB

---

## 🔍 Database Tables Used

### 1. Users Table (Authentication)
```sql
SELECT * FROM attendance_db.users WHERE email = 'rahul@student.com';

Result:
┌─────────┬──────────────────────┬──────────┬──────────────┬─────────┬────────┐
│ user_id │ email                │ password │ name         │ role    │ status │
├─────────┼──────────────────────┼──────────┼──────────────┼─────────┼────────┤
│ 11      │ rahul@student.com   │ 123      │ Rahul Patel  │ student │ active │
└─────────┴──────────────────────┴──────────┴──────────────┴─────────┴────────┘
```

### 2. Students Table (Profile)
```sql
SELECT * FROM attendance_db.students WHERE user_id = 11;

Result:
┌────────────┬─────────┬──────────┬──────────────┬──────────┐
│ student_id │ user_id │ roll_no  │ name         │ batch_id │
├────────────┼─────────┼──────────┼──────────────┼──────────┤
│ 1          │ 11      │ R001     │ Rahul Patel  │ 1        │
└────────────┴─────────┴──────────┴──────────────┴──────────┘
```

### 3. Attendance Table (Optional - for full data)
```sql
SELECT COUNT(*) as total, 
       SUM(CASE WHEN status='present' THEN 1 ELSE 0 END) as present 
FROM attendance_db.attendance 
WHERE student_id = 1;

Result: (Currently empty - ready for attendance records)
```

---

## 🚀 Complete Test Flow Diagram

```
START
  ↓
┌─────────────────────────────┐
│ User opens login.html       │
│ Sees login form             │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│ User enters:                │
│ • Email: rahul@student.com  │
│ • Password: 123             │
│ • Role: Student             │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│ User clicks: [LOGIN]        │
└──────────────┬──────────────┘
               ↓
        ┌──────────────────────────────────────┐
        │  FRONTEND (auth.js)                  │
        │  validate input                      │
        │  send POST to LoginApiServlet        │
        └──────────────┬───────────────────────┘
                       ↓
        ┌──────────────────────────────────────┐
        │  SERVLET (LoginApiServlet)           │
        │  validate email, password, role      │
        │  call: userDAO.authenticateUser()    │
        └──────────────┬───────────────────────┘
                       ↓
        ┌──────────────────────────────────────┐
        │  DAO (UserDAO)                       │
        │  Execute SQL:                        │
        │  SELECT * FROM users                 │
        │  WHERE email=? AND role=?            │
        └──────────────┬───────────────────────┘
                       ↓
        ┌──────────────────────────────────────┐
        │  JDBC (DBConnection)                 │
        │  Create connection to MySQL          │
        │  Execute prepared statement          │
        └──────────────┬───────────────────────┘
                       ↓
        ┌──────────────────────────────────────┐
        │  DATABASE (MySQL)                    │
        │  Return user record:                 │
        │  user_id=11, name=Rahul Patel       │
        │  role=student, status=active         │
        └──────────────┬───────────────────────┘
                       ↓
        ┌──────────────────────────────────────┐
        │  DAO (UserDAO)                       │
        │  Compare password: "123" == "123"    │
        │  ✓ Match! Return User object         │
        └──────────────┬───────────────────────┘
                       ↓
        ┌──────────────────────────────────────┐
        │  SERVLET (LoginApiServlet)           │
        │  Create session:                     │
        │  • userId = 11                       │
        │  • userRole = student                │
        │  • userName = Rahul Patel            │
        │  Return: {status: success}           │
        └──────────────┬───────────────────────┘
                       ↓
        ┌──────────────────────────────────────┐
        │  FRONTEND (auth.js)                  │
        │  if (role === 'student') {           │
        │    location.href = 'student-dashboard.html'
        │  }                                   │
        └──────────────┬───────────────────────┘
                       ↓
┌─────────────────────────────────────┐
│ Dashboard Loads                     │
│ Shows: Student name, batch, stats   │
│ Loaded data from database           │
└──────────────┬──────────────────────┘
               ↓
         ✅ SUCCESS!
         OR
         ❌ FAILED - See error message
```

---

## 📱 Dashboard Navigation

Once logged in, you can:

1. **Overview Tab** - View profile & quick stats
2. **Attendance Tab** - See attendance history
   ```
   Query: SELECT COUNT(*), SUM(CASE WHEN status='present'...) 
          FROM attendance WHERE student_id=1
   ```

3. **Results Tab** - View marks/grades
   ```
   Query: SELECT course_id, marks_obtained FROM marks 
          WHERE student_id=1
   ```

4. **Schedule Tab** - View class schedule
   ```
   Query: SELECT course_name, schedule FROM courses 
          WHERE course_id IN (student enrolled courses)
   ```

5. **Logout Button** - Exit session & return to login

---

## 🔗 Important URLs

| Activity | URL |
|----------|-----|
| Login Page | http://localhost:8080/Student_management/login.html |
| Dashboard (after login) | http://localhost:8080/Student_management/student-dashboard.html |
| Login API | http://localhost:8080/Student_management/LoginApiServlet |
| Student API | http://localhost:8080/Student_management/StudentApiServlet |

---

## 💾 Database Connection Details

```
┌────────────────────────────────────────┐
│    MYSQL DATABASE CONFIGURATION        │
├────────────────────────────────────────┤
│ Host:     localhost                    │
│ Port:     3306                         │
│ Database: attendance_db                │
│ User:     root                         │
│ Password: (empty)                      │
│                                        │
│ JDBC URL:                              │
│ jdbc:mysql://localhost:3306/           │
│  attendance_db?useSSL=false&            │
│  serverTimezone=UTC&                   │
│  allowPublicKeyRetrieval=true           │
│                                        │
│ Driver: com.mysql.cj.jdbc.Driver      │
└────────────────────────────────────────┘
```

---

## 🎓 System Architecture (Login Flow)

```
Web Browser
    │
    ├─ login.html (HTML form)
    ├─ style.css (Styling)
    └─ auth.js (JavaScript logic)
         │
         ├─ Event listener: form submit
         ├─ Validation: email, password
         └─ Fetch: POST to LoginApiServlet
              │
         Tomcat Server (Port 8080)
              │
              ├─ LoginApiServlet
              │   ├─ GET/POST handler
              │   ├─ Parameter validation
              │   └─ Calls UserDAO
              │        │
              │   UserDAO
              │        ├─ authenticateUser(email, password, role)
              │        ├─ Gets DBConnection
              │        └─ Executes SQL query
              │             │
              │        DBConnection
              │             ├─ DriverManager.getConnection()
              │             └─ Returns Connection object
              │                  │
              │             MySQL Server
              │                  ├─ Query: SELECT * FROM users
              │                  │          WHERE email=? AND role=?
              │                  ├─ Result: User record
              │                  └─ Response: ResultSet
              │
              ├─ DAO processes result
              ├─ Compare password
              ├─ Create session
              └─ Return JSON response
                   │
    Browser
         ├─ Receive JSON
         ├─ Store userId in sessionStorage
         ├─ Redirect to dashboard
         │
    student-dashboard.html
         ├─ Check sessionStorage
         ├─ Load StudentApiServlet
         └─ Display student data
```

---

## ✅ READY TO TEST!

**You are all set to perform the student login test:**

1. ✅ Application Running
2. ✅ Database Connected
3. ✅ Sample Student Data Available
4. ✅ Login Page Open
5. ✅ Dashboard Ready

**👉 Next Step: Enter student credentials and click LOGIN**

---

**Created:** 2024
**Status:** Ready for Testing
**Environment:** Tomcat 9 + MySQL 8.0 + Java 1.8

