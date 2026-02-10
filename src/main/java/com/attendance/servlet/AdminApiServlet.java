package com.attendance.servlet;

import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.attendance.dao.*;
import com.attendance.util.JsonUtil;

public class AdminApiServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO = new UserDAO();
    private StudentDAO studentDAO = new StudentDAO();
    private BatchDAO batchDAO = new BatchDAO();
    private CourseDAO courseDAO = new CourseDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        try {
            HttpSession session = request.getSession(false);
            if (session == null || !session.getAttribute("userRole").equals("admin")) {
                out.print(JsonUtil.createErrorResponse("Unauthorized"));
                return;
            }
            
            String action = request.getParameter("action");
            
            if ("getTeachers".equals(action)) {
                getTeachers(out);
            } else if ("getStudents".equals(action)) {
                getStudents(out);
            } else if ("getBatches".equals(action)) {
                getBatches(out);
            } else if ("getCourses".equals(action)) {
                getCourses(out);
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
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        try {
            HttpSession session = request.getSession(false);
            if (session == null || !session.getAttribute("userRole").equals("admin")) {
                out.print(JsonUtil.createErrorResponse("Unauthorized"));
                return;
            }
            
            int userId = (int) session.getAttribute("userId");
            String action = request.getParameter("action");
            
            if ("addBatch".equals(action)) {
                addBatch(request, out, userId);
            } else if ("addTeacher".equals(action)) {
                addTeacher(request, out);
            } else if ("addStudent".equals(action)) {
                addStudent(request, out);
            } else if ("addCourse".equals(action)) {
                addCourse(request, out);
            } else if ("deleteTeacher".equals(action)) {
                deleteTeacher(request, out);
            } else if ("deleteStudent".equals(action)) {
                deleteStudent(request, out);
            } else if ("deleteBatch".equals(action)) {
                deleteBatch(request, out);
            } else if ("deleteCourse".equals(action)) {
                deleteCourse(request, out);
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
    
    private void getTeachers(PrintWriter out) throws Exception {
        List<Map<String, Object>> teachers = userDAO.getTeachersList();
        Map<String, Object> response = new HashMap<>();
        response.put("teachers", teachers);
        out.print(JsonUtil.toJson(response));
    }
    
    private void getStudents(PrintWriter out) throws Exception {
        List<Map<String, Object>> students = userDAO.getStudentsList();
        Map<String, Object> response = new HashMap<>();
        response.put("students", students);
        out.print(JsonUtil.toJson(response));
    }
    
    private void getBatches(PrintWriter out) throws Exception {
        List<Map<String, Object>> batches = batchDAO.getAllBatches();
        Map<String, Object> response = new HashMap<>();
        response.put("batches", batches);
        out.print(JsonUtil.toJson(response));
    }
    
    private void getCourses(PrintWriter out) throws Exception {
        List<Map<String, Object>> courses = courseDAO.getAllCourses();
        Map<String, Object> response = new HashMap<>();
        response.put("courses", courses);
        out.print(JsonUtil.toJson(response));
    }
    
    private void addBatch(HttpServletRequest request, PrintWriter out, int userId) throws Exception {
        String batchName = request.getParameter("batchName");
        int semester = Integer.parseInt(request.getParameter("semester"));
        
        boolean success = batchDAO.addBatch(batchName, semester, userId);
        if (success) {
            out.print(JsonUtil.createSuccessResponse("Batch added successfully", new HashMap<>()));
        } else {
            out.print(JsonUtil.createErrorResponse("Failed to add batch"));
        }
    }
    
    private void addTeacher(HttpServletRequest request, PrintWriter out) throws Exception {
        String email = request.getParameter("email");
        String name = request.getParameter("name");
        String department = request.getParameter("department");
        String phone = request.getParameter("phone");
        String password = "teacher123";
        
        boolean success = userDAO.addTeacher(email, name, password, department, phone);
        if (success) {
            out.print(JsonUtil.createSuccessResponse("Teacher added successfully", new HashMap<>()));
        } else {
            out.print(JsonUtil.createErrorResponse("Failed to add teacher"));
        }
    }
    
    private void addStudent(HttpServletRequest request, PrintWriter out) throws Exception {
        String rollNo = request.getParameter("rollNo");
        String email = request.getParameter("email");
        String name = request.getParameter("name");
        int batchId = Integer.parseInt(request.getParameter("batchId"));
        String phone = request.getParameter("phone");
        String password = "student123";
        
        boolean success = userDAO.addStudent(email, name, password, rollNo, batchId, phone);
        if (success) {
            out.print(JsonUtil.createSuccessResponse("Student added successfully", new HashMap<>()));
        } else {
            out.print(JsonUtil.createErrorResponse("Failed to add student"));
        }
    }
    
    private void addCourse(HttpServletRequest request, PrintWriter out) throws Exception {
        String courseCode = request.getParameter("courseCode");
        String courseName = request.getParameter("courseName");
        int semester = Integer.parseInt(request.getParameter("semester"));
        int maxMarks = Integer.parseInt(request.getParameter("maxMarks"));
        
        boolean success = courseDAO.addCourse(courseCode, courseName, semester, maxMarks);
        if (success) {
            out.print(JsonUtil.createSuccessResponse("Course added successfully", new HashMap<>()));
        } else {
            out.print(JsonUtil.createErrorResponse("Failed to add course"));
        }
    }
    
    private void deleteTeacher(HttpServletRequest request, PrintWriter out) throws Exception {
        int teacherId = Integer.parseInt(request.getParameter("id"));
        boolean success = userDAO.deleteTeacher(teacherId);
        if (success) {
            out.print(JsonUtil.createSuccessResponse("Teacher deleted", new HashMap<>()));
        } else {
            out.print(JsonUtil.createErrorResponse("Failed to delete teacher"));
        }
    }
    
    private void deleteStudent(HttpServletRequest request, PrintWriter out) throws Exception {
        int studentId = Integer.parseInt(request.getParameter("id"));
        boolean success = studentDAO.deleteStudent(studentId);
        if (success) {
            out.print(JsonUtil.createSuccessResponse("Student deleted", new HashMap<>()));
        } else {
            out.print(JsonUtil.createErrorResponse("Failed to delete student"));
        }
    }
    
    private void deleteBatch(HttpServletRequest request, PrintWriter out) throws Exception {
        int batchId = Integer.parseInt(request.getParameter("id"));
        boolean success = batchDAO.deleteBatch(batchId);
        if (success) {
            out.print(JsonUtil.createSuccessResponse("Batch deleted", new HashMap<>()));
        } else {
            out.print(JsonUtil.createErrorResponse("Failed to delete batch"));
        }
    }
    
    private void deleteCourse(HttpServletRequest request, PrintWriter out) throws Exception {
        int courseId = Integer.parseInt(request.getParameter("id"));
        boolean success = courseDAO.deleteCourse(courseId);
        if (success) {
            out.print(JsonUtil.createSuccessResponse("Course deleted", new HashMap<>()));
        } else {
            out.print(JsonUtil.createErrorResponse("Failed to delete course"));
        }
    }
}
