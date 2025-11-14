package com.exam.service;

import java.time.LocalDate;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exam.custom_exception.InvalidResource;
import com.exam.dto.ApiResponse;
import com.exam.dto.CourseDTO;
import com.exam.entities.Category;
import com.exam.entities.Course;
import com.exam.entities.Status;
import com.exam.repository.CourseRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Transactional
@Service
@Getter
@Setter
@AllArgsConstructor
public class CourseServiceImpl implements CourseService {

	@Autowired
	private final CourseRepository courseRepository;
	@Autowired
	private final ModelMapper modelMapper;

	@Override
	public ApiResponse addNewCourse(CourseDTO newCourse) {
		System.out.println(newCourse);
//		Course course = courseRepository.findByName(newCourse.getName())
//				.orElseThrow(() -> new ResourceAlreadyExists("Similar Course name already Exists!!"));

		if (courseRepository.existsByName(newCourse.getName())) {
			return new ApiResponse("Similar course already present!", "failed!");
		}

		if (newCourse.getStartDate().isBefore(LocalDate.now())
				|| newCourse.getEndDate().isBefore(newCourse.getStartDate())) {
			return new ApiResponse("Invalid Dates!", "failed!");
		}
		if (newCourse.getName().isBlank() || newCourse.getName().isEmpty()) {
			return new ApiResponse("Invalid Name!!", "failed!");

		}
		if (!(newCourse.getCategory().equals(Category.COMPUTER) || newCourse.getCategory().equals(Category.JAVA)
				|| newCourse.getCategory().equals(Category.DBT) || newCourse.getCategory().equals(Category.PYTHON))) {
			return new ApiResponse("Invalid Category [COMPUTER,DBT,PYTHON,JAVA]!!", "failed!");
		}

		Course course = modelMapper.map(newCourse, Course.class);
		System.out.println(course);
		course.setStatus(Status.ACTIVE);
		Course persistentEntity = courseRepository.save(course);

		return new ApiResponse("Course Added succefully with id : " + persistentEntity.getId(), "Success");

	}

	@Override
	public ApiResponse fetchAllCoursesByCategory(Category category) {
		try {
			List<Course> list = courseRepository.findAllByCategory(category);
			System.out.println(list);
			if (list.isEmpty()) {
				return new ApiResponse("No data found!", "404");
			}
			return new ApiResponse("Found", "200", list);

		} catch (RuntimeException e) {
			return new ApiResponse(e.getMessage(), "Failed!");
		}

	}

	@Override
	public ApiResponse deleteCourse(Long courseId) {
		Course course = courseRepository.findById(courseId).orElseThrow(() -> new InvalidResource("No course found with id : "+courseId));
		
		course.setStatus(Status.INACTIVE);
		
		return new ApiResponse("Course deleted!!", "Success!!!");

	}
	
	

}
