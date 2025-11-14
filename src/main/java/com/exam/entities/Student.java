package com.exam.entities;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "students")
@AttributeOverride(name = "id" , column = @Column(name = "student_id"))
public class Student extends BaseEntity{
	
	@Column(nullable =  false)
	private String name;
	
	@Column(nullable =  false)
	private String email;
	
	@Column(nullable =  false)
	private String password;
	
	@Column(nullable =  false)
	private int marks;
	
	@ManyToOne
	@JoinColumn(name = "course_id" )
//	@Cascade(CascadeType.ALL)
	private Course course;
	
}
