package com.exam.dto;

import java.time.LocalDate;

import com.exam.entities.Category;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CourseDTO {
	
	private String name;

	private Category category;

	private LocalDate startDate;

	private LocalDate endDate;

	private int fees;

	private int marks;


	
	
}
