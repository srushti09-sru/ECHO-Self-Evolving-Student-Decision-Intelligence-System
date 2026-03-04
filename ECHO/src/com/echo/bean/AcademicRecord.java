package com.echo.bean;

public class AcademicRecord {

    private int recordId;
    private int studentId;
    private String subject;
    private int marks;

    public AcademicRecord() {}

    public AcademicRecord(int recordId, int studentId,
                          String subject, int marks) {
        this.recordId = recordId;
        this.studentId = studentId;
        this.subject = subject;
        this.marks = marks;
    }

    public int getRecordId() { return recordId; }
    public void setRecordId(int recordId) { this.recordId = recordId; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }
}
