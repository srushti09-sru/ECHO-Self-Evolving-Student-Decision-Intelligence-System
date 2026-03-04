package com.echo.dao;

import com.echo.bean.Feedback;
import com.echo.util.ConnectionFactory;
import java.sql.*;

public class FeedbackDAOImpl implements FeedbackDAO {

    Connection con = ConnectionFactory.getConnection();

    @Override
    public void addFeedback(Feedback feedback) {
        try {
        	PreparedStatement ps = con.prepareStatement(
        		    "INSERT INTO feedback(rec_id, rating, comments) VALUES (?, ?, ?)"
        		);

        		ps.setInt(1, feedback.getRecId());   // ✅ Correct
        		ps.setInt(2, feedback.getRating());
        		ps.setString(3, feedback.getComments());
        		ps.executeUpdate();
            System.out.println("Feedback Added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void viewFeedbacks() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM feedback");

            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " | " +
                        rs.getInt(2) + " | " +
                        rs.getInt(3) + " | " +
                        rs.getString(4)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteFeedback(int feedbackId) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM feedback WHERE feedback_id=?"
            );
            ps.setInt(1, feedbackId);
            ps.executeUpdate();
            System.out.println("Feedback Deleted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
