package com.response;

import java.time.LocalDateTime;

public class ErrorVo {
	
	private LocalDateTime date;
	private String message;
	private int status;
	private String error;
	
	public LocalDateTime getDate() {
		return date;
	}
	public void setDate(LocalDateTime date) {
		this.date = date;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	
	public ErrorVo(LocalDateTime date, String message, int status, String error) {
		super();
		this.date = date;
		this.message = message;
		this.status = status;
		this.error = error;
	}
	
	
	
	
}
