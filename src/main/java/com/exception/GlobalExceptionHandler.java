package com.exception;


import java.time.LocalDateTime;

import org.springframework.boot.context.properties.bind.validation.ValidationErrors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpServerErrorException.InternalServerError;
import org.springframework.web.context.request.WebRequest;

import com.response.ErrorVo;
import com.response.ResponseVo;



@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<ErrorVo> handleResourceNotFound(ResourceNotFoundException ex, WebRequest request){
		ErrorVo error = new ErrorVo(
				LocalDateTime.now(),
				"Resource Not Found",
				HttpStatus.NOT_FOUND.value(),
				ex.getMessage()
			);
	
	return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
	
}
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorVo> handleIllegalArgException(IllegalArgumentException ex, WebRequest request) {
		ErrorVo error = new ErrorVo(
				LocalDateTime.now(),
				"Illegal Argument Exception",
				HttpStatus.BAD_REQUEST.value(),
				ex.getMessage()
				);
		
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(InternalServerError.class)
	public ResponseEntity<ErrorVo> handleGlobalException(IllegalArgumentException ex, WebRequest request){
		ErrorVo error = new ErrorVo(
				LocalDateTime.now(),
				"Internal Server Error",
				HttpStatus.INTERNAL_SERVER_ERROR.value(),
				ex.getMessage()
				);
		
		return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(ValidationException.class)
	public ResponseEntity<ErrorVo> handleValidationException(ValidationException ex, WebRequest request){
		ErrorVo error = new ErrorVo(
				LocalDateTime.now(),
				"Validation Error",
				HttpStatus.INTERNAL_SERVER_ERROR.value(),
				ex.getMessage()
				);
		
		return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
}
