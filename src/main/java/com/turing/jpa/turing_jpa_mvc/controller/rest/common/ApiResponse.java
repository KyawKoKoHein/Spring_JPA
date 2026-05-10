package com.turing.jpa.turing_jpa_mvc.controller.rest.common;



import java.util.Date;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ApiResponse {
	private HttpStatus status;
	private String code;
	private String message;
	private Date responseAt; 
	
	public ApiResponse(HttpStatus status, String code, String message) {
		this.status = status;
		this.code = code;
		this.message = message;
		this.responseAt = new Date();
	}
}
