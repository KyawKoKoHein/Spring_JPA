package com.turing.jpa.turing_jpa_mvc.controller.rest.api;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.turing.jpa.turing_jpa_mvc.controller.rest.common.ApiSuccessResponse;
import com.turing.jpa.turing_jpa_mvc.controller.rest.exception.BeanValidationException;
import com.turing.jpa.turing_jpa_mvc.controller.rest.exception.NotFoundException;
import com.turing.jpa.turing_jpa_mvc.dto.ActorDto;

import jakarta.validation.Valid;

@RequestMapping("/api/actor")
public interface ActorApi {
	@GetMapping
	ResponseEntity<ApiSuccessResponse<List<ActorDto>>> getAllMovies();
	
	@GetMapping(value = "/{actorId}")
	ResponseEntity<ApiSuccessResponse<ActorDto>> getMovieById(@PathVariable Long actorId) throws NotFoundException;
	
	@PostMapping
	ResponseEntity<ApiSuccessResponse<ActorDto>> saveActor(@Valid ActorDto actorDto, BindingResult result)
			throws BeanValidationException;
	
	@PutMapping(value = "/{actorId}")
	ResponseEntity<ApiSuccessResponse<ActorDto>> updateActor(@PathVariable Long actorId,
			@Valid ActorDto actorDto, BindingResult result) throws BeanValidationException, NotFoundException;
	
	@DeleteMapping(value = "/{actorId}")
	ResponseEntity<ApiSuccessResponse<ActorDto>> deleteActor(@PathVariable Long actorId) throws NotFoundException;
	
}
