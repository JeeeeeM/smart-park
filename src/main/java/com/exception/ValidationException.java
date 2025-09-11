package com.exception;

public class ValidationException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3590623719872953899L;

	public ValidationException(String message) {
	    super(message);
	}
}
