package com.turing.jpa.turing_jpa_mvc.controller.rest.api.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turing.jpa.turing_jpa_mvc.controller.rest.api.MovieApi;
import com.turing.jpa.turing_jpa_mvc.controller.rest.common.ApiSuccessResponse;
import com.turing.jpa.turing_jpa_mvc.controller.rest.common.ApiUtil;
import com.turing.jpa.turing_jpa_mvc.controller.rest.common.SuccessCode;
import com.turing.jpa.turing_jpa_mvc.controller.rest.exception.BeanValidationException;
import com.turing.jpa.turing_jpa_mvc.controller.rest.exception.NotFoundException;
import com.turing.jpa.turing_jpa_mvc.dto.ActorDto;
import com.turing.jpa.turing_jpa_mvc.dto.MovieDto;
import com.turing.jpa.turing_jpa_mvc.service.MovieService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/movies")
public class MovieApiController implements MovieApi {

	@Autowired
	MovieService movieService;

	@Autowired
	ApiUtil apiUtil;
	

	@Override
	public ResponseEntity<ApiSuccessResponse<List<MovieDto>>> getAllMovies() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String currentPrincipalName = authentication.getName();
		
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		log.info("User has authorities: " + userDetails.getAuthorities());

		log.info("Loggined username " + currentPrincipalName);
		List<MovieDto> movieDto = this.movieService.getAllMovies();

		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get By Id", movieDto);
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<MovieDto>> getMovieById(Long movieId) throws NotFoundException {

		MovieDto movieDto = this.movieService.getMovieById(movieId);

		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get By Id", movieDto);
	}

	@Override
	@PostMapping
	public ResponseEntity<ApiSuccessResponse<MovieDto>> createMovie(@Valid @RequestBody MovieDto movieDto,
			BindingResult bindingResult) throws BeanValidationException {

		if (bindingResult.hasErrors()) {
			throw new BeanValidationException(bindingResult.getAllErrors());
		} else {
			MovieDto savedMovie = this.movieService.saveMovie(movieDto);

			return apiUtil.buildSuccessResponse(HttpStatus.CREATED, SuccessCode.SUCCESS.toString(), "Save movie",
					savedMovie);
		}

	}

	@Override
	public ResponseEntity<ApiSuccessResponse<MovieDto>> updateMovie(Long movieId, @Valid MovieDto movieDto,
			BindingResult bindingResult) throws BeanValidationException, NotFoundException {

		if (bindingResult.hasErrors()) {
			throw new BeanValidationException(bindingResult.getAllErrors());
		} else {
			movieDto.setId(movieId);
			MovieDto updatedMovie = this.movieService.updateMovie(movieDto);

			return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Updated movie",
					updatedMovie);
		}
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<MovieDto>> deleteMovie(Long movieId) throws NotFoundException {
		MovieDto movieDto = this.movieService.deleteMovieById(movieId);

		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Deleted movie", movieDto);
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<List<ActorDto>>> getActorsInMovie(Long movieId) throws NotFoundException {
		List<ActorDto> actors = this.movieService.getActorsInMovie(movieId);
		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get all actors in movie",
				actors);
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<ActorDto>> assignActorIntoMovie(Long movieId, Long actorId)
			throws NotFoundException {
		ActorDto actorDto = this.movieService.assignActorToMovie(movieId, actorId);

		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Assigned Actor", actorDto);
	}

}
