package com.exam.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exam.custom_exception.InvalidResource;
import com.exam.dto.ApiResponse;
import com.exam.dto.StudentDTO;
import com.exam.entities.Course;
import com.exam.entities.Status;
import com.exam.entities.Student;
import com.exam.repository.CourseRepository;
import com.exam.repository.StudentRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Service
@Transactional
public class StudentServiceImpl implements StudentService {

	@Autowired
	private final StudentRepository studentRepository;
	@Autowired
	private final ModelMapper mapper;

	@Autowired
	private final CourseRepository courseRepository;

	@Override
	public ApiResponse addStudent(StudentDTO newStudentDetails) {
		if (studentRepository.existsByEmail(newStudentDetails.getEmail())) {
			return new ApiResponse("Student Already Exists!!", "Failed!");
		}

		Course course = courseRepository.findById(newStudentDetails.getCourseId())
				.orElseThrow(() -> new InvalidResource("No course found with id : " + newStudentDetails.getCourseId()));

		if (newStudentDetails.getMarks() < course.getMarks()) {
			return new ApiResponse("Insufficient Marks", "Failed!");

		}
		
		if(course.getStatus() == Status.INACTIVE) {
			return new ApiResponse("Course is Inactive!", "Failed!");
		}

		Student student = mapper.map(newStudentDetails, Student.class);

		student.setCourse(course);
		student.setStatus(Status.ACTIVE);

		Student persistentStudent = studentRepository.save(student);

		return new ApiResponse("Student registered with id : " + persistentStudent.getId(), "Success!!");
	}

	@Override
	public ApiResponse removeStudent(Long studentId) {
		Student student = studentRepository.findById(studentId).orElseThrow(() -> new InvalidResource("No student found with id : "+ studentId));
		
	
		studentRepository.delete(student);
//		student.setStatus(Status.INACTIVE);
		
		return new ApiResponse("Student id : "+ studentId + " Removed!!", "Successfully");
	}

}
