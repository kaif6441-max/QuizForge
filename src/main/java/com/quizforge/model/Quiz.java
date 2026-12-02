package com.quizforge.model;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
@Entity
public class Quiz {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 @Column(length=2000) private String description;
 @Column(nullable=false) private Integer durationMinutes;
 @Column(nullable=false) private Integer marksPerQuestion=1;
 @Column(nullable=false) private Integer negativeMarks=0;
 @Column(nullable=false) private boolean published=false;
 private Instant createdAt=Instant.now();
 @ManyToOne(fetch=FetchType.LAZY) private AppUser createdBy;
 @OneToMany(mappedBy="quiz", cascade=CascadeType.ALL, orphanRemoval=true) private List<Question> questions=new ArrayList<>();
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public Integer getDurationMinutes(){return durationMinutes;} public void setDurationMinutes(Integer v){durationMinutes=v;}
 public Integer getMarksPerQuestion(){return marksPerQuestion;} public void setMarksPerQuestion(Integer v){marksPerQuestion=v;}
 public Integer getNegativeMarks(){return negativeMarks;} public void setNegativeMarks(Integer v){negativeMarks=v;}
 public boolean isPublished(){return published;} public void setPublished(boolean v){published=v;}
 public Instant getCreatedAt(){return createdAt;} public AppUser getCreatedBy(){return createdBy;} public void setCreatedBy(AppUser v){createdBy=v;}
 public List<Question> getQuestions(){return questions;}
}
