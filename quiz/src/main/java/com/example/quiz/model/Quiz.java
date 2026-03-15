package com.example.quiz.model;

import jakarta.persistence.*;

import java.util.List;
@Entity
@Table(name="quiz")
public class Quiz {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int quizId;
    private String title;

    @ElementCollection // This handles the List of Integers
    @CollectionTable(
            name = "quiz_questions", // This creates the separate table for IDs
            joinColumns = @JoinColumn(name = "quiz_id")
    )
    @Column(name = "question_id") // This names the column for the IDs
    private List<Integer> questionsId;

    public Quiz() {
    }

    public Quiz(int quizId, String title, List<Integer> questionsId) {
        this.quizId = quizId;
        this.title = title;
        this.questionsId = questionsId;
    }

    public int getQuizId() {
        return quizId;
    }

    public void setQuizId(int quizId) {
        this.quizId = quizId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Integer> getQuestionsId() {
        return questionsId;
    }

    public void setQuestionsId(List<Integer> questionsId) {
        this.questionsId = questionsId;
    }
// ... constructors, getters, and setters ...
}