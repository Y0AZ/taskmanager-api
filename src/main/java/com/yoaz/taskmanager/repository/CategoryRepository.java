package com.yoaz.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yoaz.taskmanager.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

}
