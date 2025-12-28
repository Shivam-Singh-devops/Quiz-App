package com.shivam.QuizApp.service;

import com.shivam.QuizApp.model.Question;
import com.shivam.QuizApp.model.QuestionWrapper;
import com.shivam.QuizApp.model.Quiz;
import com.shivam.QuizApp.model.Response;
import com.shivam.QuizApp.repo.QuestionRepo;
import com.shivam.QuizApp.repo.QuizRepo;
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
    QuestionRepo questionRepo;

    @Autowired
    QuizRepo quizRepo;

    public ResponseEntity<String> createQ(String category, int nQ, String title) {

        List<Question> questions=questionRepo.findRandomQuestionByCategory(category,nQ);

        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);

        quizRepo.save(quiz);

        return new ResponseEntity<>("Quiz Created and your id is "+quiz.getId(),
                HttpStatus.CREATED);

    }

    public ResponseEntity<List<QuestionWrapper>> getQ(int id) {
        Optional<Quiz> quiz=quizRepo.findById(id);
        List<Question> questionsFromDB=quiz.get().getQuestions();
        List<QuestionWrapper> questionForUser=new ArrayList<>();
        for(Question q: questionsFromDB){
            QuestionWrapper qw=new QuestionWrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),
                    q.getOption2(),q.getOption3(),q.getOption4());
             questionForUser.add(qw);
        }
        return new ResponseEntity<>(questionForUser,HttpStatus.OK);
    }

    public ResponseEntity<Integer> Calculate(int id, List<Response> responses) {
        Quiz quiz=quizRepo.findById(id).get();
        List<Question> questions=quiz.getQuestions();
        int i=0;
        int right=0;
        for (Response r: responses){
            if (r.getResponse().equals(questions.get(i).getRightAnswer())){
                right++;
            }
            i++;
        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
