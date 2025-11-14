package com.exam.custom_exception;

@SuppressWarnings("serial")
public class InvalidResource extends RuntimeException{

	public InvalidResource(String msg)
	{
		super(msg);
	}
}
