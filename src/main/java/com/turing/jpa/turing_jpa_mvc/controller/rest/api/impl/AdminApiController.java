package com.turing.jpa.turing_jpa_mvc.controller.rest.api.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turing.jpa.turing_jpa_mvc.controller.rest.common.ApiSuccessResponse;
import com.turing.jpa.turing_jpa_mvc.controller.rest.common.ApiUtil;
import com.turing.jpa.turing_jpa_mvc.controller.rest.common.SuccessCode;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/admin")
public class AdminApiController {
	@Autowired
	ApiUtil apiUtil;

	@GetMapping
	public ResponseEntity<ApiSuccessResponse<String>> getAdminData() {
		log.info("Admin API 1");
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String currentPrincipalName = authentication.getName();
		log.info("Admin API 2");

		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		log.info("Admin API 3");
		log.info("User has authorities: " + userDetails.getAuthorities());

		log.info("Loggined username " + currentPrincipalName);

		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get Admin ", "Data");
	}
}
