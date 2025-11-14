package com.exam.custom_exception;

@SuppressWarnings("serial")
public class ResourceAlreadyExists extends RuntimeException{

	public ResourceAlreadyExists(String msg)
	{
		super(msg);
	}
}
