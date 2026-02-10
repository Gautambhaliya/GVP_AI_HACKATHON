package com.attendance.model;

public class Batch {
    private int batchId;
    private String batchName;
    private int semester;
    private int createdBy;
    
    public Batch() {}
    
    public Batch(int batchId, String batchName, int semester, int createdBy) {
        this.batchId = batchId;
        this.batchName = batchName;
        this.semester = semester;
        this.createdBy = createdBy;
    }
    
    public int getBatchId() { return batchId; }
    public void setBatchId(int batchId) { this.batchId = batchId; }
    
    public String getBatchName() { return batchName; }
    public void setBatchName(String batchName) { this.batchName = batchName; }
    
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
    
    public int getCreatedBy() { return createdBy; }
    public void setCreatedBy(int createdBy) { this.createdBy = createdBy; }
}
