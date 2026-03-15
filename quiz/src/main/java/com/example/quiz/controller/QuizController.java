package com.example.quiz.controller;


import com.example.quiz.model.QuestionWrapper;
import com.example.quiz.model.QuizDto;
import com.example.quiz.model.Response;
import com.example.quiz.service.QuizService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {
    @Autowired
    QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String>createQuiz(@RequestBody QuizDto quizDto){

        return quizService.createQuiz(quizDto.getCategory(),quizDto.getQuizNums(),quizDto.getTitle())
;}
    @GetMapping("/user/{id}")
        public ResponseEntity<List<QuestionWrapper>>getQuestionsForUser(@PathVariable Integer id){

            return quizService.getQuizForUser(id);

    }

@PostMapping("/submit/{id}")
public  ResponseEntity<Integer> getRightAnswer(@PathVariable Integer id,@RequestBody List<Response>responses){
        return quizService.getRightAnswers(id,responses);
}




}
