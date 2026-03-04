package com.echo.dao;

public interface RecommendationDAO {

    void generateRecommendation(int studentId);
    void viewRecommendations();
    void deleteRecommendation(int recId);
}
