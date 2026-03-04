package com.echo.bean;

public class Student {

    private int studentId;
    private String name;
    private String email;
    private double cgpa;

    public Student() {}

    public Student(int studentId, String name,
                   String email, double cgpa) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.cgpa = cgpa;
    }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public double getCgpa() { return cgpa; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }
}
