package com.echo.bean;

public class Feedback {

    private int feedbackId;
    private int recId;
    private int rating;
    private String comments;
    
    public Feedback() {}

    public Feedback(int feedbackId, int recId,
                    int rating, String comments) {
        this.feedbackId = feedbackId;
        this.recId = recId;
        this.rating = rating;
        this.comments = comments;
    }

    public int getFeedbackId() { return feedbackId; }
    public void setFeedbackId(int feedbackId) {
        this.feedbackId = feedbackId;
    }

    public int getRecId() { return recId; }
    public void setRecId(int recId) { this.recId = recId; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComments() { return comments; }
    public void setComments(String comments) {
        this.comments = comments;
    }
}
