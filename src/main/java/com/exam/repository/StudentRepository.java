package com.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exam.entities.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{
	
	Boolean existsByEmailAndCourseId(String email,Long id);
	Boolean existsByEmail(String email);

	
}
