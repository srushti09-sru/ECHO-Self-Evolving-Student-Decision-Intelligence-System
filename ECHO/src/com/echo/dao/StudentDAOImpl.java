package com.echo.dao;

import com.echo.bean.Student;
import com.echo.util.ConnectionFactory;

import java.sql.*;

public class StudentDAOImpl implements StudentDAO {

    Connection con = ConnectionFactory.getConnection();

    // ✅ CREATE
    @Override
    public void addStudent(Student student) {
        try {
            String sql = "INSERT INTO student VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getName());
            ps.setString(3, student.getEmail());
            ps.setDouble(4, student.getCgpa());
            ps.executeUpdate();
            System.out.println("Student Added Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ READ ALL
    @Override
    public void viewStudents() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM student");

            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " | " +
                        rs.getString(2) + " | " +
                        rs.getString(3) + " | " +
                        rs.getDouble(4)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ READ ONE
    @Override
    public Student getStudentById(int id) {
        try {
            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM student WHERE student_id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDouble("cgpa")
                );
            } else {
                return null;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    // ✅ UPDATE
    @Override
    public void updateStudent(Student student) {
        try {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE student SET name=?, email=?, cgpa=? WHERE student_id=?"
            );

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setDouble(3, student.getCgpa());
            ps.setInt(4, student.getStudentId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ DELETE
    @Override
    public void deleteStudent(int studentId) {

        try (Connection con = ConnectionFactory.getConnection()) {

            con.setAutoCommit(false); // Start Transaction

            // 1️⃣ Get recommendation IDs of this student
            String getRecSql = "SELECT rec_id FROM recommendation WHERE student_id = ?";
            PreparedStatement psGetRec = con.prepareStatement(getRecSql);
            psGetRec.setInt(1, studentId);
            ResultSet rs = psGetRec.executeQuery();

            while (rs.next()) {

                int recId = rs.getInt("rec_id");

                // 2️⃣ Delete feedback for each recommendation
                String deleteFeedback = "DELETE FROM feedback WHERE rec_id = ?";
                PreparedStatement psFeedback = con.prepareStatement(deleteFeedback);
                psFeedback.setInt(1, recId);
                psFeedback.executeUpdate();
            }

            // 3️⃣ Delete recommendations
            String deleteRec = "DELETE FROM recommendation WHERE student_id = ?";
            PreparedStatement psRec = con.prepareStatement(deleteRec);
            psRec.setInt(1, studentId);
            psRec.executeUpdate();

            // 4️⃣ Delete academic records
            String deleteAcademic = "DELETE FROM academic_record WHERE student_id = ?";
            PreparedStatement psAcad = con.prepareStatement(deleteAcademic);
            psAcad.setInt(1, studentId);
            psAcad.executeUpdate();

            // 5️⃣ Finally delete student
            String deleteStudent = "DELETE FROM student WHERE student_id = ?";
            PreparedStatement psStudent = con.prepareStatement(deleteStudent);
            psStudent.setInt(1, studentId);

            int rows = psStudent.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }

            con.commit(); // Commit transaction

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

