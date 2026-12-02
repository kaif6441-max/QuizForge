package com.quizforge.model;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
@Table(uniqueConstraints=@UniqueConstraint(columnNames={"quiz_id","student_id"}))
public class QuizAttempt {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(nullable=false) private Quiz quiz;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(nullable=false) private AppUser student;
 @Column(nullable=false) private Instant startedAt=Instant.now();
 private Instant submittedAt;
 private Integer score;
 @Column(nullable=false) private boolean submitted=false;
 public Long getId(){return id;} public Quiz getQuiz(){return quiz;} public void setQuiz(Quiz v){quiz=v;}
 public AppUser getStudent(){return student;} public void setStudent(AppUser v){student=v;}
 public Instant getStartedAt(){return startedAt;} public void setStartedAt(Instant v){startedAt=v;}
 public Instant getSubmittedAt(){return submittedAt;} public void setSubmittedAt(Instant v){submittedAt=v;}
 public Integer getScore(){return score;} public void setScore(Integer v){score=v;}
 public boolean isSubmitted(){return submitted;} public void setSubmitted(boolean v){submitted=v;}
}
