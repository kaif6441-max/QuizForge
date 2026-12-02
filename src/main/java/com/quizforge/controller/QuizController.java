package com.quizforge.controller;
import com.quizforge.dto.QuizDtos.*;import com.quizforge.model.*;import com.quizforge.repository.*;
import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import org.springframework.web.server.ResponseStatusException;import java.util.*;
@RestController @RequestMapping("/api/quizzes")
public class QuizController {
 private final QuizRepository quizzes;private final QuestionRepository questions;
 public QuizController(QuizRepository q,QuestionRepository r){quizzes=q;questions=r;}
 @GetMapping public List<QuizView> list(){return quizzes.findByPublishedTrueOrderByCreatedAtDesc().stream().map(this::view).toList();}
 @GetMapping("/{id}/questions") public List<QuestionView> questions(@PathVariable Long id){Quiz q=quizzes.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));if(!q.isPublished())throw new ResponseStatusException(HttpStatus.NOT_FOUND);return questions.findByQuizId(id).stream().map(x->new QuestionView(x.getId(),x.getText(),x.getOptionA(),x.getOptionB(),x.getOptionC(),x.getOptionD())).toList();}
 private QuizView view(Quiz q){return new QuizView(q.getId(),q.getTitle(),q.getDescription(),q.getDurationMinutes(),questions.findByQuizId(q.getId()).size(),q.getMarksPerQuestion(),q.getNegativeMarks(),q.isPublished());}
}
