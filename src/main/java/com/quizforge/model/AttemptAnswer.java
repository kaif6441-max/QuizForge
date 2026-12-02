package com.quizforge.model;
import jakarta.persistence.*;
@Entity @Table(uniqueConstraints=@UniqueConstraint(columnNames={"attempt_id","question_id"}))
public class AttemptAnswer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(nullable=false) private QuizAttempt attempt;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(nullable=false) private Question question;
 private String selectedOption;
 public Long getId(){return id;} public QuizAttempt getAttempt(){return attempt;} public void setAttempt(QuizAttempt v){attempt=v;}
 public Question getQuestion(){return question;} public void setQuestion(Question v){question=v;}
 public String getSelectedOption(){return selectedOption;} public void setSelectedOption(String v){selectedOption=v;}
}
