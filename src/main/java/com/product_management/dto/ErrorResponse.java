package com.product_management.dto;

import java.time.LocalDateTime;

public class ErrorResponse {

	private LocalDateTime timestamp;
	private Integer status;
	private String error;
	private String message;
	private String path;

	// Default Constructor
	public ErrorResponse() {
		super();
		this.timestamp = LocalDateTime.now();
	}

	// Constructor with essential fields
	public ErrorResponse(Integer status, String error, String message) {
		super();
		this.timestamp = LocalDateTime.now();
		this.status = status;
		this.error = error;
		this.message = message;
	}

	// Full Constructor
	public ErrorResponse(LocalDateTime timestamp, Integer status, String error, String message, String path) {
		super();
		this.timestamp = timestamp != null ? timestamp : LocalDateTime.now();
		this.status = status;
		this.error = error;
		this.message = message;
		this.path = path;
	}

	// Getters and Setters

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

}
