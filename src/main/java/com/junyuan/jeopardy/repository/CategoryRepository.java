package com.junyuan.jeopardy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.junyuan.jeopardy.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{

}
