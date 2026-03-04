package com.echo.bean;

public class Recommendation {

    private int recId;
    private int studentId;
    private String career;
    private double confidence;

    public Recommendation() {}

    public Recommendation(int studentId, String career, double confidence) {
        this.studentId = studentId;
        this.career = career;
        this.confidence = confidence;
    }

    public int getRecId() { return recId; }
    public void setRecId(int recId) { this.recId = recId; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getCareer() { return career; }
    public void setCareer(String career) { this.career = career; }

    public double getConfidence() { return confidence; }
    public void setConfidence(double confidence) { this.confidence = confidence; }
}
