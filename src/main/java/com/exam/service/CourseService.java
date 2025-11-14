package com.exam.service;

import com.exam.dto.ApiResponse;
import com.exam.dto.CourseDTO;
import com.exam.entities.Category;

public interface CourseService {
	
	public ApiResponse addNewCourse(CourseDTO newCourse);
	public ApiResponse fetchAllCoursesByCategory(Category category);
	public ApiResponse deleteCourse(Long courseId);
}
