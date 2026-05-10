package com.turing.jpa.turing_jpa_mvc.controller.rest.common;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ApiErrorResponse extends ApiResponse {
	private HttpStatus status;
	private String code;
	private String message;
	private List<String> errors;
	
	public ApiErrorResponse(HttpStatus status, String errorCode, String message, List<String> errors) {
		super(status, errorCode, message);
		this.errors = errors;
	}
	
	public ApiErrorResponse(HttpStatus status, String errorCode, String message, String error) {
		super(status, errorCode, message);
		errors = Arrays.asList(error);
	}
	
}
