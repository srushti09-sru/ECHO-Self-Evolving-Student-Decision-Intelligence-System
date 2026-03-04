package com.echo.dao;

import com.echo.util.ConnectionFactory;
import java.sql.*;

public class RecommendationDAOImpl implements RecommendationDAO {

    Connection con = ConnectionFactory.getConnection();

    @Override
    public void generateRecommendation(int studentId) {

        try (Connection con = ConnectionFactory.getConnection()) {

            // ================= STEP 1: Get CGPA =================
            String cgpaSql = "SELECT cgpa FROM student WHERE student_id = ?";
            PreparedStatement ps1 = con.prepareStatement(cgpaSql);
            ps1.setInt(1, studentId);
            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {
                System.out.println("Student Not Found!");
                return;
            }

            double cgpa = rs1.getDouble("cgpa");

            // ================= STEP 2: Get Academic Records =================
            String recordSql = "SELECT subject, marks FROM academic_record WHERE student_id = ?";
            PreparedStatement ps2 = con.prepareStatement(recordSql);
            ps2.setInt(1, studentId);
            ResultSet rs2 = ps2.executeQuery();

            double totalMarks = 0;
            int count = 0;
            int highestMarks = 0;
            String bestSubject = "";

            while (rs2.next()) {

                String subject = rs2.getString("subject");
                int marks = rs2.getInt("marks");

                totalMarks += marks;
                count++;

                if (marks > highestMarks) {
                    highestMarks = marks;
                    bestSubject = subject;
                }
            }

            if (count == 0) {
                System.out.println("No academic records found!");
                return;
            }

            double average = totalMarks / count;

            // ================= STEP 3: Career Mapping =================
            String baseCareer;

            if (bestSubject.equalsIgnoreCase("Java") ||
                bestSubject.equalsIgnoreCase("Programming")) {

                baseCareer = "Software Developer";

            } else if (bestSubject.equalsIgnoreCase("Mathematics")) {

                baseCareer = "Data Scientist";

            } else if (bestSubject.equalsIgnoreCase("Networking")) {

                baseCareer = "Network Engineer";

            } else if (bestSubject.equalsIgnoreCase("Database")) {

                baseCareer = "Database Administrator";

            } else {

                baseCareer = "IT Professional";
            }

            // ================= STEP 4: CGPA Level Enhancement =================
            String careerLevel;

            if (cgpa >= 8.5) {
                careerLevel = "Advanced " + baseCareer;
            } else if (cgpa >= 7.0) {
                careerLevel = "Professional " + baseCareer;
            } else if (cgpa >= 6.0) {
                careerLevel = "Entry Level " + baseCareer;
            } else {
                careerLevel = "Skill Development Program";
            }

            // ================= STEP 5: Confidence Calculation =================
            double confidence = ((cgpa / 10.0) * 0.5) + ((average / 100.0) * 0.5);

            // ================= STEP 6: Store Recommendation =================
            String insertSql = "INSERT INTO recommendation(student_id, career, confidence) VALUES (?, ?, ?)";
            PreparedStatement ps3 = con.prepareStatement(insertSql);
            ps3.setInt(1, studentId);
            ps3.setString(2, careerLevel);
            ps3.setDouble(3, confidence);

            ps3.executeUpdate();

            // ================= OUTPUT =================
            System.out.println("\n===== RECOMMENDATION GENERATED =====");
            System.out.println("CGPA: " + cgpa);
            System.out.println("Strongest Subject: " + bestSubject);
            System.out.println("Average Marks: " + average);
            System.out.println("Suggested Career: " + careerLevel);
            System.out.println("Confidence Score: " + confidence);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void viewRecommendations() {

        try (Connection con = ConnectionFactory.getConnection()) {

            String sql = "SELECT * FROM recommendation";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("\nRecommendation ID: " + rs.getInt("rec_id"));
                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Career: " + rs.getString("career"));
                System.out.println("Confidence: " + rs.getDouble("confidence"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteRecommendation(int recId) {

        try (Connection con = ConnectionFactory.getConnection()) {

            String sql = "DELETE FROM recommendation WHERE rec_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, recId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Recommendation Deleted Successfully!");
            } else {
                System.out.println("Recommendation Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
