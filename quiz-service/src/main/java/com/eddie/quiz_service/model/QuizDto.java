package com.eddie.quiz_service.model;

import lombok.Data;

@Data
public class QuizDto {
    private String category;
    private int noOfQ;
    private String title;
}
