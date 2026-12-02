package com.quizforge.controller;
import com.quizforge.dto.QuizDtos.*; import com.quizforge.model.*; import com.quizforge.repository.*;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException;
import java.util.*;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final QuizRepository quizzes;private final QuestionRepository questions;private final UserRepository users;
 public AdminController(QuizRepository q,QuestionRepository r,UserRepository u){quizzes=q;questions=r;users=u;}
 @GetMapping("/quizzes") public List<QuizView> all(){return quizzes.findAll().stream().map(this::view).toList();}
 @PostMapping("/quizzes") public QuizView create(@Valid @RequestBody CreateQuiz b,org.springframework.security.core.Authentication a){Quiz q=new Quiz();q.setTitle(b.title().trim());q.setDescription(b.description());q.setDurationMinutes(b.durationMinutes());q.setMarksPerQuestion(b.marksPerQuestion());q.setNegativeMarks(b.negativeMarks());q.setCreatedBy(users.findByEmail(a.getName()).orElseThrow());return view(quizzes.save(q));}
 @PostMapping("/quizzes/{id}/questions") public QuestionView addQuestion(@PathVariable Long id,@Valid @RequestBody CreateQuestion b){Quiz q=quizzes.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Quiz not found"));if(q.isPublished())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Unpublish quiz before editing");Question x=new Question();x.setQuiz(q);x.setText(b.text().trim());x.setOptionA(b.optionA());x.setOptionB(b.optionB());x.setOptionC(b.optionC());x.setOptionD(b.optionD());x.setCorrectOption(b.correctOption());return questionView(questions.save(x));}
 @PatchMapping("/quizzes/{id}/publish") public QuizView publish(@PathVariable Long id){Quiz q=quizzes.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));if(questions.findByQuizId(id).isEmpty())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Add at least one question first");q.setPublished(!q.isPublished());return view(quizzes.save(q));}
 private QuizView view(Quiz q){return new QuizView(q.getId(),q.getTitle(),q.getDescription(),q.getDurationMinutes(),questions.findByQuizId(q.getId()).size(),q.getMarksPerQuestion(),q.getNegativeMarks(),q.isPublished());}
 private QuestionView questionView(Question q){return new QuestionView(q.getId(),q.getText(),q.getOptionA(),q.getOptionB(),q.getOptionC(),q.getOptionD());}
}
