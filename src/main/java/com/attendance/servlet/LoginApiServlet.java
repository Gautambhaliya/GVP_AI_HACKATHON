package com.attendance.servlet;

import java.io.*;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.attendance.dao.UserDAO;
import com.attendance.model.User;
import com.attendance.util.JsonUtil;
import com.attendance.util.ValidationUtil;

public class LoginApiServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        try {
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String role = request.getParameter("role");
            
            if (!ValidationUtil.validateEmail(email)) {
                out.print("{\"success\":false,\"message\":\"Invalid email format\"}");
                return;
            }
            
            if (!ValidationUtil.validatePassword(password)) {
                out.print("{\"success\":false,\"message\":\"Invalid password\"}");
                return;
            }
            
            if (!ValidationUtil.validateRole(role)) {
                out.print("{\"success\":false,\"message\":\"Invalid role\"}");
                return;
            }
            
            User user = userDAO.authenticateUser(email, password, role);
            
            if (user != null && user.getStatus().equals("active")) {
                HttpSession session = request.getSession();
                session.setAttribute("userId", user.getId());
                session.setAttribute("userEmail", user.getEmail());
                session.setAttribute("userRole", user.getRole());
                session.setAttribute("userName", user.getName());
                session.setMaxInactiveInterval(30 * 60);
                
                // Return success response in format expected by frontend
                String jsonResponse = "{\"success\":true,\"message\":\"Login successful\",\"userId\":" + user.getId() + ",\"role\":\"" + user.getRole() + "\"}";
                out.print(jsonResponse);
            } else {
                out.print("{\"success\":false,\"message\":\"Invalid credentials or account inactive\"}");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"success\":false,\"message\":\"Server error: " + escapeJson(e.getMessage()) + "\"}");
        } finally {
            out.flush();
            out.close();
        }
    }
    
    private static String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r");
    }
    
    @Override
    protected void doOptions(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setStatus(HttpServletResponse.SC_OK);
    }
}
