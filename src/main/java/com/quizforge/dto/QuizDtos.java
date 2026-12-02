package com.quizforge.dto;
import jakarta.validation.constraints.*;
public class QuizDtos {
 public record CreateQuiz(@NotBlank @Size(max=150) String title,@Size(max=2000) String description,@Min(1) @Max(240) int durationMinutes,@Min(1) @Max(100) int marksPerQuestion,@Min(0) @Max(100) int negativeMarks){}
 public record CreateQuestion(@NotBlank @Size(max=2000) String text,@NotBlank String optionA,@NotBlank String optionB,@NotBlank String optionC,@NotBlank String optionD,@Pattern(regexp="A|B|C|D") String correctOption){}
 public record QuestionView(Long id,String text,String optionA,String optionB,String optionC,String optionD){}
 public record QuizView(Long id,String title,String description,int durationMinutes,int questionCount,int marksPerQuestion,int negativeMarks,boolean published){}
 public record AnswerRequest(@NotNull Long questionId,@Pattern(regexp="A|B|C|D") String selectedOption){}
 public record ResultView(Long attemptId,String quizTitle,int score,int totalQuestions,int correct,int wrong,int unanswered,boolean submitted){}
}
