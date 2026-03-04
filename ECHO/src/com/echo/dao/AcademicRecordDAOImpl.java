package com.echo.dao;

import com.echo.bean.AcademicRecord;
import com.echo.util.ConnectionFactory;
import java.sql.*;

public class AcademicRecordDAOImpl implements AcademicRecordDAO {

    Connection con = ConnectionFactory.getConnection();

   
    @Override
    public void addRecord(AcademicRecord record) {
        try {

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO academic_record(student_id, subject, marks) VALUES (?, ?, ?)"
            );

            ps.setInt(1, record.getStudentId());
            ps.setString(2, record.getSubject());
            ps.setInt(3, record.getMarks());

            ps.executeUpdate();

            System.out.println("Academic Record Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void viewRecords() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM academic_record");

            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " | " +
                        rs.getInt(2) + " | " +
                        rs.getString(3) + " | " +
                        rs.getInt(4)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public AcademicRecord getRecordById(int recordId) {
        try {
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM academic_record WHERE record_id=?"
            );

            ps.setInt(1, recordId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new AcademicRecord(
                        rs.getInt("record_id"),
                        rs.getInt("student_id"),
                        rs.getString("subject"),
                        rs.getInt("marks")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    @Override
    public void updateRecord(AcademicRecord record) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE academic_record SET subject=?, marks=? WHERE record_id=?"
            );
            ps.setString(1, record.getSubject());
            ps.setInt(2, record.getMarks());
            ps.setInt(3, record.getRecordId());
            ps.executeUpdate();
            System.out.println("Record Updated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteRecord(int recordId) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM academic_record WHERE record_id=?"
            );
            ps.setInt(1, recordId);
            ps.executeUpdate();
            System.out.println("Record Deleted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
