package com.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {

	private String message;
	private String status;
	private Object data;
	public ApiResponse(String message, String status) {
		super();
		this.message = message;
		this.status = status;
	}

	
	
	
}
