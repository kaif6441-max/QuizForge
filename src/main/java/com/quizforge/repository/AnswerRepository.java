package com.quizforge.repository;
import com.quizforge.model.AttemptAnswer; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface AnswerRepository extends JpaRepository<AttemptAnswer,Long>{ Optional<AttemptAnswer> findByAttemptIdAndQuestionId(Long attemptId,Long questionId); }
