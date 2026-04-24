package com.example.Quizzzy.Service;

import java.util.ArrayList;
import java.util.List;

import javax.swing.text.html.HTML;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.Quizzzy.Model.Question;
import com.example.Quizzzy.Repo.QuestionRepo;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo quesRepo;

    public ResponseEntity<List<Question>> getAllQuestions(){
        try {
            return new ResponseEntity<>(quesRepo.findAll(),HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.INTERNAL_SERVER_ERROR);
    }
    public ResponseEntity<List<Question>> getAllQuestionsByCategory(String cat){
        try {
            return new ResponseEntity<>(quesRepo.findByCategoryIgnoreCase(cat),HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<Question> AddQuestion(Question q){
        try {
            return new ResponseEntity<>(quesRepo.save(q),HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new Question(),HttpStatus.INTERNAL_SERVER_ERROR);
    }

    
}
