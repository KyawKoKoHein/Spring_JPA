package com.turing.jpa.turing_jpa_mvc.service;

import java.util.List;

import com.turing.jpa.turing_jpa_mvc.controller.rest.exception.NotFoundException;
import com.turing.jpa.turing_jpa_mvc.dto.ActorDto;

public interface ActorService {

	List<ActorDto> getAllActors();
	ActorDto getActorById(Long actorId) throws NotFoundException;
	ActorDto saveActor(ActorDto actorDto);
	ActorDto updateActor(ActorDto actorDto) throws NotFoundException;
	ActorDto deleteActor(Long actorId)throws NotFoundException;
}
