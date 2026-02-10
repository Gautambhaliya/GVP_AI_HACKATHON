package com.attendance.model;

public class PerformanceSummary {
    private int summaryId;
    private int studentId;
    private double gpa;
    private double attendancePercentage;
    private String academicStatus;
    
    public PerformanceSummary() {}
    
    public PerformanceSummary(int summaryId, int studentId, double gpa, double attendancePercentage) {
        this.summaryId = summaryId;
        this.studentId = studentId;
        this.gpa = gpa;
        this.attendancePercentage = attendancePercentage;
    }
    
    public int getSummaryId() { return summaryId; }
    public void setSummaryId(int summaryId) { this.summaryId = summaryId; }
    
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    
    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    
    public double getAttendancePercentage() { return attendancePercentage; }
    public void setAttendancePercentage(double attendancePercentage) { this.attendancePercentage = attendancePercentage; }
    
    public String getAcademicStatus() { return academicStatus; }
    public void setAcademicStatus(String academicStatus) { this.academicStatus = academicStatus; }
}
