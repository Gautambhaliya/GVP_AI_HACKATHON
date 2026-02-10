package com.attendance.servlet;

import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.attendance.dao.*;
import com.attendance.util.JsonUtil;

public class StudentApiServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentDAO studentDAO = new StudentDAO();
    private AttendanceDAO attendanceDAO = new AttendanceDAO();
    private MarksDAO marksDAO = new MarksDAO();
    private CourseDAO courseDAO = new CourseDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        try {
            HttpSession session = request.getSession(false);
            if (session == null || !session.getAttribute("userRole").equals("student")) {
                out.print(JsonUtil.createErrorResponse("Unauthorized"));
                return;
            }
            
            int userId = (int) session.getAttribute("userId");
            String action = request.getParameter("action");
            
            if ("getDashboardStats".equals(action)) {
                getDashboardStats(userId, out);
            } else {
                out.print(JsonUtil.createErrorResponse("Unknown action"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            out.print(JsonUtil.createErrorResponse("Server error"));
        } finally {
            out.flush();
            out.close();
        }
    }
    
    private void getDashboardStats(int userId, PrintWriter out) throws Exception {
        Map<String, Object> stats = new HashMap<>();
        
        Map<String, Object> student = studentDAO.getStudentByUserId(userId);
        if (student != null) {
            stats.put("studentName", student.get("name"));
            int studentId = (int) student.get("student_id");
            
            Map<String, Object> attendance = attendanceDAO.getStudentAttendance(studentId);
            double attendancePercentage = 0;
            if (attendance != null) {
                int total = (int) attendance.get("total");
                int present = (int) attendance.get("present");
                if (total > 0) {
                    attendancePercentage = (present * 100.0) / total;
                }
            }
            stats.put("attendancePercentage", attendancePercentage);
            
            double gpa = marksDAO.getStudentGPA(studentId);
            stats.put("gpa", gpa);
            
            long courseCount = courseDAO.getTotalCount();
            stats.put("totalCourses", courseCount);
        }
        
        out.print(JsonUtil.toJson(stats));
    }
}
