package com.bank.account_service.dto;

import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;

public class ApiResponseDto<T> {

    private int status;          // HTTP status code
    private String message;      // Success message
    private String error;        // Error message (null when success)
    private T data;              // Actual response body
    private LocalDateTime timestamp = LocalDateTime.now();

    public ApiResponseDto(int status, String message, String error, T data) {
        this.status = status;
        this.message = message;
        this.error = error;
        this.data = data;
    }

    public static <T> ApiResponseDto<T> success(String message, T data) {
        return new ApiResponseDto<>(HttpStatus.OK.value(), message, null, data);
    }

    public static <T> ApiResponseDto<T> error(HttpStatus status, String errorMessage) {
        return new ApiResponseDto<>(status.value(), null, errorMessage, null);
    }

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
	

    
}
