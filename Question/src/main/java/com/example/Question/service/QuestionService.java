package com.example.Question.service;

import com.example.Question.model.Question;
import com.example.Question.model.QuestionWrapper;
import com.example.Question.model.Response;
import com.example.Question.repo.QuestionRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

@Autowired
QuestionRepo repo;
    public ResponseEntity<List<Question>> getAllQuestions() {
        try{
        return new ResponseEntity<>(repo.findAll(), HttpStatus.OK);
    }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>>getQuestionsByCategory(String category){

             try{
        return new ResponseEntity<>(repo.findByCategoryIgnoreCase(category),HttpStatus.OK);
    }catch (Exception e){
        e.printStackTrace();
    }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
}



    public ResponseEntity<String> addQuestion(Question question) {
        try{

            repo.save(question);
            return new ResponseEntity<>("success",HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
        }

return new ResponseEntity<>("failed to add",HttpStatus.BAD_REQUEST);

    }

    public String updateQuestion(Question question) {
        repo.save(question);
        return "question updated successfully";
    }

    public String removeQuestion(int id) {
        repo.deleteById(id);
        return "question delted succefully";
    }


    public ResponseEntity<List<Integer>> getQuestionForQuiz(String category, Integer numQuestion) {
      List<Integer>questionNums=repo.findAllByCategoryAndNumber(category, numQuestion);
      return new ResponseEntity<>(questionNums,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(List<Integer> questionId) {
       List <QuestionWrapper> questionWrapper =new ArrayList<>();
        List<Question> question=new ArrayList<>();
        for (Integer id :questionId ){
            question.add(repo.findById(id).get());

        }
        for(Question question1:question){

            QuestionWrapper wrapper=new QuestionWrapper();
            wrapper.setId(question1.getId());
            wrapper.setQuestionTitle(question1.getQuestionTitle());
            wrapper.setOption1(question1.getOption1());
            wrapper.setOption2(question1.getOption2());
            wrapper.setOption3(question1.getOption3());
            wrapper.setOption4(question1.getOption4());

            questionWrapper.add(wrapper);
        }



        return new ResponseEntity<>(questionWrapper,HttpStatus.OK);

    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        Integer rightAnswer=0;

        for (Response response: responses){
            Question question=repo.findById(response.getId()).get();
            if(response.getResponse().equals(question.getRightAnswer())) {
                rightAnswer++;
            }
        }
return new ResponseEntity<>(rightAnswer,HttpStatus.OK);


    }
}

