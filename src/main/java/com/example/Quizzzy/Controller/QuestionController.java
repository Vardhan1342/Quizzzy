package com.example.Quizzzy.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Quizzzy.Model.Question;
import com.example.Quizzzy.Service.QuestionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    private QuestionService qs;

    @GetMapping("")

    public String home() {
        return "Home";
    }
    

    @GetMapping("allquestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        return qs.getAllQuestions();
    }
    @GetMapping("category")
    public ResponseEntity<List<Question>>  getMethodName(@RequestParam String type) {
        return qs.getAllQuestionsByCategory(type);
    }
    @PostMapping("path")
    public ResponseEntity<Question> addQuestion(@RequestBody Question entity) {
        return qs.AddQuestion(entity);
    }
    
}
