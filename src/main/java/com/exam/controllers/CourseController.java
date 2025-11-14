package com.exam.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exam.dto.ApiResponse;
import com.exam.dto.CourseDTO;
import com.exam.entities.Category;
import com.exam.service.CourseService;

@RestController
@RequestMapping("/course")
public class CourseController {

	@Autowired
	private CourseService courseService;

	@PostMapping("/addCourse")
	public ResponseEntity<?> addNewCourse(@RequestBody CourseDTO courseDetails) {
		System.out.println("Inside add new course");
		System.out.println(courseDetails);
		try {
			return ResponseEntity.status(HttpStatus.CREATED).body(courseService.addNewCourse(courseDetails));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(e.getMessage(), "Failed!"));
		}

	}

	@PostMapping("/searchCourse")
	public ResponseEntity<?> fetchAllCoursesByCategory(@RequestBody Category category) {

		try {
			return ResponseEntity.status(HttpStatus.FOUND).body(courseService.fetchAllCoursesByCategory(category));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(e.getMessage(), "Failed!"));
		}
	}

	@DeleteMapping("/deleteCourse")
	public ResponseEntity<?> deleteCourse(@RequestBody Long courseId) {

		try {
			return ResponseEntity.status(HttpStatus.FOUND).body(courseService.deleteCourse(courseId));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(e.getMessage(), "Failed!"));
		}
	}

}
