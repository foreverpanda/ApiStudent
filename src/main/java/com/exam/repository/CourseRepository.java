package com.exam.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exam.entities.Category;
import com.exam.entities.Course;

public interface CourseRepository extends JpaRepository<Course, Long>{

	Optional<Course> findByName(String courseName);
	Boolean existsByName(String courseName);
	
	List<Course> findAllByCategory(Category category);
}
