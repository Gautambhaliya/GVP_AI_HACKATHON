package com.attendance.model;

public class Student {
    private int studentId;
    private int userId;
    private String rollNo;
    private String name;
    private String email;
    private int batchId;
    private String phone;
    private String createdAt;
    
    public Student() {}
    
    public Student(int studentId, int userId, String rollNo, String name, String email, int batchId, String phone) {
        this.studentId = studentId;
        this.userId = userId;
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
        this.batchId = batchId;
        this.phone = phone;
    }
    
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    
    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public int getBatchId() { return batchId; }
    public void setBatchId(int batchId) { this.batchId = batchId; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
