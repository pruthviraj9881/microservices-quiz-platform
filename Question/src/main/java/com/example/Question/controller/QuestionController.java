package com.example.Question.controller;


import com.example.Question.model.Question;
import com.example.Question.model.QuestionWrapper;
import com.example.Question.model.Response;
import com.example.Question.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    @Autowired
    QuestionService questionService;
    @GetMapping("allQuestion")
 public ResponseEntity<List<Question>> quizController(){

        return questionService.getAllQuestions();
}
// find by catgory
    @GetMapping("category/{category}")
            public ResponseEntity<List<Question>>quizByCatgory(@PathVariable String category){

            return questionService.getQuestionsByCategory(category);
            }

            @PostMapping("addQuestion")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
             return questionService.addQuestion(question);

            }

            @PutMapping("id/{id}")
        public String changeQuiz(@PathVariable int id,@RequestBody Question question){
                // Manually set the ID from the URL onto the object
                question.setId(id);
        return questionService.updateQuestion(question);
            }

            @DeleteMapping("id/{id}")
            public String deleteQuiz(@PathVariable int id){


    return questionService.removeQuestion(id);
}
@GetMapping("generate")
public ResponseEntity<List<Integer>>getQuestionForQuiz(@RequestParam String category,@RequestParam Integer numQuestion){

        return questionService.getQuestionForQuiz(category,numQuestion);

    }

    @PostMapping("getQuestion")
    public ResponseEntity<List<QuestionWrapper>>getQuestionsFromId(@RequestBody List<Integer>questionId){
        return  questionService.getQuestionFromId(questionId);
    }
    @PostMapping("getScore")
    public ResponseEntity<Integer>getScore(@RequestBody List<Response>responses){
        return questionService.getScore(responses);

    }

}











