package com.junyuan.jeopardy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.junyuan.jeopardy.model.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
	
}
