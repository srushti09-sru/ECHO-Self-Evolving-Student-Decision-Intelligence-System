package com.echo.dao;

import com.echo.bean.Feedback;

public interface FeedbackDAO {

    void addFeedback(Feedback feedback);
    void viewFeedbacks();
    void deleteFeedback(int feedbackId);
}
