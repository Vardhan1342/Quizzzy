package com.example.Quizzzy.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Quizzzy.Model.Question;

@Repository
public interface QuestionRepo extends JpaRepository<Question,Integer>{
  List<Question> findByCategoryIgnoreCase(String category);
}
