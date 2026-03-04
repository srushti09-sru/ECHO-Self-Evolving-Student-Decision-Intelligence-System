package com.echo.dao;

import com.echo.bean.Student;

public interface StudentDAO {

    void addStudent(Student student);      // CREATE
    void viewStudents();                   // READ (All)
    Student getStudentById(int id);        // READ (One)
    void updateStudent(Student student);   // UPDATE
    void deleteStudent(int id);            // DELETE
}
