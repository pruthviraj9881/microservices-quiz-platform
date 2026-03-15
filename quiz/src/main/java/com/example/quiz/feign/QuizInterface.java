package com.example.quiz.feign;


import com.example.quiz.model.QuestionWrapper;
import com.example.quiz.model.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@FeignClient("Question")

public interface QuizInterface {

    @GetMapping("question/generate")
    public ResponseEntity<List<Integer>>getQuestionForQuiz(@RequestParam String category,@RequestParam Integer numQuestion);


    @PostMapping("question/getQuestion")
    public ResponseEntity<List<QuestionWrapper>>getQuestionsFromId
            (@RequestBody List<Integer>questionId);

    @PostMapping("question/getScore")
    public ResponseEntity<Integer>getScore(@RequestBody List<Response>responses);

    }






