package com.quizforge.repository;
import com.quizforge.model.Quiz; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface QuizRepository extends JpaRepository<Quiz,Long>{ List<Quiz> findByPublishedTrueOrderByCreatedAtDesc(); }
