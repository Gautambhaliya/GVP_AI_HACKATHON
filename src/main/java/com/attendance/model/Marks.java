package com.attendance.model;

public class Marks {
    private int marksId;
    private int studentId;
    private int courseId;
    private double marks;
    private String examType;
    private int createdBy;
    
    public Marks() {}
    
    public Marks(int marksId, int studentId, int courseId, double marks, String examType) {
        this.marksId = marksId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.marks = marks;
        this.examType = examType;
    }
    
    public int getMarksId() { return marksId; }
    public void setMarksId(int marksId) { this.marksId = marksId; }
    
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    
    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }
    
    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }
    
    public String getExamType() { return examType; }
    public void setExamType(String examType) { this.examType = examType; }
    
    public int getCreatedBy() { return createdBy; }
    public void setCreatedBy(int createdBy) { this.createdBy = createdBy; }
}
