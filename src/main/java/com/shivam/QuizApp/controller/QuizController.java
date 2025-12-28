package com.shivam.QuizApp.controller;

import com.shivam.QuizApp.model.QuestionWrapper;
import com.shivam.QuizApp.model.Response;
import com.shivam.QuizApp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {
    @Autowired
    QuizService service;

    @PostMapping("create")
    public ResponseEntity<String> createQ(@RequestParam String category,@RequestParam int nQ,
                                          @RequestParam String title){
        return service.createQ(category,nQ,title);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuestion(@PathVariable int id){
        return service.getQ(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> Calculate(@PathVariable int id,
                                             @RequestBody List<Response> responses){

        return service.Calculate(id,responses);
    }
}
