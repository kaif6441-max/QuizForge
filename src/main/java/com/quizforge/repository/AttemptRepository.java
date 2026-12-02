package com.quizforge.repository;
import com.quizforge.model.QuizAttempt; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface AttemptRepository extends JpaRepository<QuizAttempt,Long>{ Optional<QuizAttempt> findByQuizIdAndStudentId(Long quizId,Long studentId); List<QuizAttempt> findByStudentIdOrderByStartedAtDesc(Long studentId); }
