package com.shivam.QuizApp.repo;

import com.shivam.QuizApp.model.Question;
import com.shivam.QuizApp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;



@Repository
public interface QuizRepo extends JpaRepository<Quiz,Integer> {


}
