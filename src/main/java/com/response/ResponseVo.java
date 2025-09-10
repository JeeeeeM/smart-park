package com.response;


import java.time.LocalDateTime;

public class ResponseVo<T> {

	private LocalDateTime date;
	private String message;
	private int status;
	private String error;
	private T data;
	
	
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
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
	public ResponseVo(LocalDateTime date, String message, int status, String error, T data) {
		super();
		this.date = date;
		this.message = message;
		this.status = status;
		this.error = error;
		this.data = data;
	}
	
	

}
