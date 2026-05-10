package com.turing.jpa.turing_jpa_mvc.controller.rest.api.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.turing.jpa.turing_jpa_mvc.controller.rest.api.ActorApi;
import com.turing.jpa.turing_jpa_mvc.controller.rest.common.ApiSuccessResponse;
import com.turing.jpa.turing_jpa_mvc.controller.rest.common.ApiUtil;
import com.turing.jpa.turing_jpa_mvc.controller.rest.common.SuccessCode;
import com.turing.jpa.turing_jpa_mvc.controller.rest.exception.BeanValidationException;
import com.turing.jpa.turing_jpa_mvc.controller.rest.exception.NotFoundException;
import com.turing.jpa.turing_jpa_mvc.dao.BookDao;
import com.turing.jpa.turing_jpa_mvc.dto.ActorDto;
import com.turing.jpa.turing_jpa_mvc.dto.MovieDto;
import com.turing.jpa.turing_jpa_mvc.service.ActorService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class ActorApiController implements ActorApi {

	private final BookDao bookDao;
	@Autowired
	ActorService actorService;

	@Autowired
	ApiUtil apiUtil;

	ActorApiController(BookDao bookDao) {
		this.bookDao = bookDao;
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<List<ActorDto>>> getAllMovies() {
		List<ActorDto> actors = this.actorService.getAllActors();
		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get All Actors", actors);
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<ActorDto>> getMovieById(Long actorId) throws NotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<ActorDto>> saveActor(@Valid @RequestBody ActorDto actorDto,
			BindingResult bindingResult) throws BeanValidationException {
		if (bindingResult.hasErrors()) {
			throw new BeanValidationException(bindingResult.getAllErrors());
		} else {
			ActorDto savedActor = this.actorService.saveActor(actorDto);
			return apiUtil.buildSuccessResponse(HttpStatus.CREATED, SuccessCode.SUCCESS.toString(), "Save Actor",
					savedActor);
		}
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<ActorDto>> updateActor(Long actorId, @Valid @RequestBody ActorDto actorDto,
			BindingResult bindingResult) throws BeanValidationException, NotFoundException {

		if (bindingResult.hasErrors()) {
			throw new BeanValidationException(bindingResult.getAllErrors());
		} else {
			actorDto.setId(actorId);
			ActorDto savedActor = this.actorService.saveActor(actorDto);
			return apiUtil.buildSuccessResponse(HttpStatus.CREATED, SuccessCode.SUCCESS.toString(), "Update Actor",
					savedActor);
		}
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<ActorDto>> deleteActor(Long actorId) throws NotFoundException {
		ActorDto deletedActor = this.actorService.deleteActor(actorId);
		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Deleted Actor",
				deletedActor);
	}
}
