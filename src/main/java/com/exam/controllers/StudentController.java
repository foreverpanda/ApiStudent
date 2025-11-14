package com.exam.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exam.dto.ApiResponse;
import com.exam.dto.StudentDTO;
import com.exam.service.StudentService;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@RestController
@RequestMapping("/student")
public class StudentController {

	@Autowired
	private final StudentService studentService;

	@PostMapping("register")
	public ResponseEntity<?> registerNewStudent(@RequestBody StudentDTO newStudentDetails) {
		try {
			return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addStudent(newStudentDetails));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(e.getMessage(), "FAILED!!"));
		}
	}

	@DeleteMapping("/removeStudent")
	public ResponseEntity<?> removeStudent(@RequestBody Long studentId) {
		try {
			return ResponseEntity.status(HttpStatus.CREATED).body(studentService.removeStudent(studentId));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(e.getMessage(), "FAILED!!"));
		}
	}

}
