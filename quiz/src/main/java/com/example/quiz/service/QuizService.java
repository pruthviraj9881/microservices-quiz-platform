package com.example.quiz.service;

import com.example.quiz.feign.QuizInterface;
import com.example.quiz.model.QuestionWrapper;
import com.example.quiz.model.Quiz;
import com.example.quiz.model.Response;
import com.example.quiz.repo.QuizRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    QuizRepo quizRepo;
    @Autowired
    QuizInterface feign;
//    @Autowired
//    QuestionRepo repo;

    public ResponseEntity<String> createQuiz(String category, int quizNums, String title) {


        List<Integer> questions =feign.getQuestionForQuiz(category,quizNums).getBody();

//        this needs to interact with question service
//
//
        Quiz q1 = new Quiz();
        q1.setTitle(title);

        q1.setQuestionsId(questions);

        quizRepo.save(q1);
//
        return new ResponseEntity<>("successfully created ", HttpStatus.CREATED);
    }

    public  ResponseEntity<List<QuestionWrapper>> getQuizForUser(int id) {
        // so here we are now fetch quiz according to id  from Quiz
        Quiz quiz=quizRepo.findById(id).get();

        List<Integer>quizId=quiz.getQuestionsId();

        ResponseEntity<List<QuestionWrapper>>questionWrappers=feign.getQuestionsFromId(quizId);

        return questionWrappers;



    }


    public ResponseEntity<Integer> getRightAnswers(Integer id, List<Response> responses) {
        ResponseEntity<Integer> getRightAnswer=feign.getScore(responses);
        return getRightAnswer;}}