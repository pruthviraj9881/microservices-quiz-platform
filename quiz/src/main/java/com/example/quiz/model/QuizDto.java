package com.example.quiz.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import org.springframework.web.bind.annotation.RequestParam;

@Data
public class QuizDto {
    private String category;
    private int quizNums;
    private String title;

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuizNums() {
        return quizNums;
    }

    public void setQuizNums(int quizNums) {
        this.quizNums = quizNums;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public QuizDto() {

    }

    public QuizDto(String category, int quizNums, String title) {
        this.category = category;
        this.quizNums = quizNums;
        this.title = title;
    }
}
