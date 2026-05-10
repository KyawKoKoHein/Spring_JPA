package com.turing.jpa.turing_jpa_mvc.service;

import java.util.List;

import com.turing.jpa.turing_jpa_mvc.controller.rest.exception.NotFoundException;
import com.turing.jpa.turing_jpa_mvc.dto.ActorDto;
import com.turing.jpa.turing_jpa_mvc.dto.MovieDto;

public interface MovieService {

	List<MovieDto> getAllMovies();
	MovieDto getMovieById(Long movieId);
	MovieDto saveMovie(MovieDto movieDto);
	MovieDto updateMovie(MovieDto movieDto) throws NotFoundException ;
	MovieDto deleteMovieById(Long movieId) throws NotFoundException;
	List<ActorDto> getActorsInMovie(Long movieId)throws NotFoundException;
	ActorDto assignActorToMovie(Long movieId, Long actorId) throws NotFoundException;
}
