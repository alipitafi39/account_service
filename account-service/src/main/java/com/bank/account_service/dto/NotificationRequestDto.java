package com.bank.account_service.dto;

public class NotificationRequestDto {

	private String email;
    private String message;
        
	public NotificationRequestDto(String email, String message) {
		super();
		this.email = email;
		this.message = message;
	}
	
	@Override
	public String toString() {
		return "NotificationRequestDto [email=" + email + ", message=" + message + "]";
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
    
    
	
}
