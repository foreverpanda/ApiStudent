package com.exam.service;

import com.exam.dto.ApiResponse;
import com.exam.dto.StudentDTO;

public interface StudentService {

	public ApiResponse addStudent(StudentDTO newStudentDetails);
	public ApiResponse removeStudent(Long studentId);
}
